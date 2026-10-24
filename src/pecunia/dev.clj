(ns pecunia.dev
  (:require [clojure.pprint :as pprint]))

(def colors
  {:green  "\u001B[32m"
   :blue   "\u001B[34m"
   :red    "\u001B[31m"
   :orange "\u001B[38;5;208m"
   :reset  "\u001B[0m"})

(defn print-inspection
  [{:keys [color value]}]
  (let [ansi-color (get colors color)]
    (when ansi-color
      (print ansi-color))
    (pprint/pprint value)
    (when ansi-color
      (print (:reset colors)))
    (flush)))

(defn inspect-with-color [color value]
  (tap> {:color color :value value})
  value)

(defn inspect [value]
  (inspect-with-color nil value))

(defn inspect-green [value]
  (inspect-with-color :green value))

(defn inspect-blue [value]
  (inspect-with-color :blue value))

(defn inspect-red [value]
  (inspect-with-color :red value))

(defn inspect-orange [value]
  (inspect-with-color :orange value))

(defn read-inspect [form]
  (list 'pecunia.dev/inspect form))

(defn read-inspect-green [form]
  (list 'pecunia.dev/inspect-green form))

(defn read-inspect-blue [form]
  (list 'pecunia.dev/inspect-blue form))

(defn read-inspect-red [form]
  (list 'pecunia.dev/inspect-red form))

(defn read-inspect-orange [form]
  (list 'pecunia.dev/inspect-orange form))

(add-tap print-inspection)
