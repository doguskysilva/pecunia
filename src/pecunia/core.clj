(ns pecunia.core
  (:require [pecunia.diplomat.http-server :as http-server])
  (:gen-class))

(defn -main
  "Starts the HTTP server."
  [& _args]
  (http-server/start))
