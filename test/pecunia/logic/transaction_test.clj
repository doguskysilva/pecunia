(ns pecunia.logic.transaction-test
  (:require [clojure.test :refer [deftest testing is use-fixtures]]
            [schema-generators.complete :as complete]
            [schema.test]
            [pecunia.models.transaction :as model]
            [pecunia.logic.transaction :as transaction]))

(use-fixtures :once schema.test/validate-schemas)

(defn transaction-fixture
  ([] (transaction-fixture {}))
  ([overrides]
   (complete/complete overrides model/Transaction)))

(deftest completed?-test
  (testing "returns true when transaction is completed"
    (let [transaction (transaction-fixture {:status :completed})]
      (is (true? (transaction/completed? transaction)))))

  (testing "returns false when transaction is pending"
    (let [transaction (transaction-fixture {:status :pending})]
      (is (false? (transaction/completed? transaction)))))

  (testing "returns false when transaction is cancelled"
    (let [transaction (transaction-fixture {:status :cancelled})]
      (is (false? (transaction/completed? transaction))))))

(deftest pending?-test
  (testing "returns true when transaction is pending"
    (let [transaction (transaction-fixture {:status :pending})]
      (is (true? (transaction/pending? transaction)))))

  (testing "returns false when transaction is completed"
    (let [transaction (transaction-fixture {:status :completed})]
      (is (false? (transaction/pending? transaction)))))

  (testing "returns false when transaction is cancelled"
    (let [transaction (transaction-fixture {:status :cancelled})]
      (is (false? (transaction/pending? transaction))))))

(defn installments-of [amount installments]
  (transaction/pay-in-installments (transaction-fixture {:amount amount})
                                   installments))

(deftest pay-in-installments-test
  (testing "divides an exact amount into equal installments"
    (is (= [4000 4000 4000] (installments-of 12000 3))))

  (testing "spreads the remainder over the first installments"
    (is (= [3334 3333 3333] (installments-of 10000 3)))
    (is (= [3 3 2 2] (installments-of 10 4))))

  (testing "returns the full amount for one installment"
    (is (= [12000] (installments-of 12000 1))))

  (testing "pads with zeros when there are more installments than units"
    (is (= [1 1 0 0 0] (installments-of 2 5))))

  (testing "splits a zero amount"
    (is (= [0 0 0] (installments-of 0 3))))

  (testing "keeps the sum for a negative amount"
    (is (= [-4 -3 -3] (installments-of -10 3))))

  (testing "handles amounts larger than a long"
    (let [amount 100000000000000000000N]
      (is (= amount (reduce + (installments-of amount 3))))))

  (testing "sum always equals the amount, with values at most one unit apart"
    (doseq [amount (range -25 26)
            n      (range 1 8)]
      (let [values (installments-of amount n)]
        (is (= n (count values)))
        (is (= amount (reduce + values)))
        (is (<= (- (apply max values) (apply min values)) 1)))))

  (testing "rejects fewer than one installment"
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"at least 1"
                          (installments-of 100 0)))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"at least 1"
                          (installments-of 100 -2))))

  (testing "validates its arguments against the schemas"
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"does not match schema"
                          (installments-of 100 1.5)))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"does not match schema"
                          (transaction/pay-in-installments {:amount 100} 2)))))

;;tear-fraser-dent
