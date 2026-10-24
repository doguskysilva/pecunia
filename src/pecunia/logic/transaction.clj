(ns pecunia.logic.transaction)

(defn pay-in-installments
  [transation installment]
  (/ (:amount transation) installment))

(defn completed?
  [transaction]
  (= :completed (:status transaction)))

(defn pending?
  [transaction]
  (= :pending (:status transaction)))
