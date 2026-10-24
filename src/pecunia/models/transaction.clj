(ns pecunia.models.transaction
  (:require [schema.core :as s]))

(s/defschema Type
  (s/enum :credit :debit))

(s/defschema Status
  (s/enum :pending :completed :cancelled))

(s/defschema Transaction
  {:id          s/Uuid
   :amount      s/Int
   :type        Type
   :status      Status
   :description s/Str
   :created-at  java.util.Date})

