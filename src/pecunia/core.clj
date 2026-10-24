(ns pecunia.core
  (:require [pecunia.diplomat.http-server :as http-server])
  (:gen-class))

(defn -main
  "I don't do a whole lot ... yet."
  [& _args]
  (http-server/start))
