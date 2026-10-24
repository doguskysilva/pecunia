(ns pecunia.logic.transaction
  (:require [schema.core :as s]
            [pecunia.models.transaction :as models.transaction]))

(s/defn pay-in-installments :- s/Bool
  [transation :- models.transaction/Transaction
   installment :- s/Int]
  (/ (:amount transation) installment))

(s/defn completed? :- s/Bool
  [transaction :- models.transaction/Transaction]
  (= :completed (:status transaction)))

(s/defn pending? :- s/Bool
  [transaction :- models.transaction/Transaction]
  (= :pending (:status transaction)))
