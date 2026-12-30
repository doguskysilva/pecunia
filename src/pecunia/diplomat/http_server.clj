(ns pecunia.diplomat.http-server
  (:require [io.pedestal.connector :as connector]
            [io.pedestal.http.jetty :as jetty]))

(def default-port 8080)

(defn responde-hello
  [_request]
  {:status  200
   :headers {"Content-Type" "text/plain; charset=utf-8"}
   :body    "Hello, World!"})

(def routes
  #{["/hello" :get responde-hello :route-name :hello-world]})

(defn parse-port
  "Returns the port number in `value`, or `default-port` when `value` is nil or blank.
  Throws when `value` is not an integer."
  [value]
  (if (seq value)
    (Integer/parseInt value)
    default-port))

(defn create-connector
  [port]
  (-> (connector/default-connector-map "0.0.0.0" port)
      (assoc :join? true)
      (connector/with-default-interceptors)
      (connector/with-routes routes)
      (jetty/create-connector nil)))

(defn start
  "Starts the server on the port given by the PORT environment variable and
  blocks until it stops."
  []
  (connector/start! (create-connector (parse-port (System/getenv "PORT")))))
