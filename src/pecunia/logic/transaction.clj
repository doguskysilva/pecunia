(ns pecunia.logic.transaction
  (:require [pecunia.models.transaction :as models.transaction]
            [schema.core :as s]))

(s/defn pay-in-installments :- [s/Int]
  "Splits the transaction amount into `installments` integer values whose sum is
  the amount. The remainder is spread, one unit each, over the first installments.
  Throws when `installments` is less than 1."
  [transaction :- models.transaction/Transaction
   installments :- s/Int]
  (when (< installments 1)
    (throw (ex-info "installments must be at least 1"
                    {:installments installments})))
  (let [amount    (:amount transaction)
        base      (quot amount installments)
        leftover  (rem amount installments)
        ;; `leftover` is negative when the amount is negative.
        step      (if (neg? leftover) -1 1)
        with-step (abs leftover)]
    (vec (concat (repeat with-step (+ base step))
                 (repeat (- installments with-step) base)))))

(s/defn completed? :- s/Bool
  [transaction :- models.transaction/Transaction]
  (= :completed (:status transaction)))

(s/defn pending? :- s/Bool
  [transaction :- models.transaction/Transaction]
  (= :pending (:status transaction)))
