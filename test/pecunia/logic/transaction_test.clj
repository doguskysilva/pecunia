(ns pecunia.logic.transaction-test
  (:require [clojure.test :refer [deftest testing is]]
            [schema-generators.complete :as complete]
            [pecunia.models.transaction :as model]
            [pecunia.logic.transaction :as transaction]))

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

(deftest pay-in-installments-test
  (testing "divides transaction amount into equal installments"
    (let [transaction (transaction-fixture {:amount 12000})]
      (is (= 4000
             (transaction/pay-in-installments transaction 3)))))

  (testing "supports fractional installment amounts"
    (let [transaction (transaction-fixture {:amount 10000})]
      (is (= 10000/3
             (transaction/pay-in-installments transaction 3)))))

  (testing "returns the full amount for one installment"
    (let [transaction (transaction-fixture {:amount 12000 :name "Douglas"})]
      (is (= 12000
             (transaction/pay-in-installments transaction 1))))))

;;tear-fraser-dent
