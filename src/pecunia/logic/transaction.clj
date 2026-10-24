(ns pecunia.logic.transaction
  (:require [pecunia.models.transaction :as models.transaction]
            [schema.core :as s]))

(s/defn pay-in-installments :- s/Bool
  [transaction :- models.transaction/Transaction
   installment :- s/Int]
  (/ (:amount transaction) installment))

(s/defn completed? :- s/Bool
  [transaction :- models.transaction/Transaction]
  (= :completed (:status transaction)))

(s/defn pending? :- s/Bool
  [transaction :- models.transaction/Transaction]
  (= :pending (:status transaction)))
