(ns closures.X56149 
  (:require
   [clojure.math :as math]))

(defn punt [x y]
  (fn [opcio & args]
    (case opcio
      :crt [x y]
      :plr (let [r (math/sqrt (+ (* x x) (* y y)))
                 θ (math/atan2 y x)]
             [r θ])
      :dst (let [p2 (first args)
                 [x2 y2] (p2 :crt)]
             (math/sqrt (+ (math/pow (- x x2) 2)
                           (math/pow (- y y2) 2))))
      (throw (ex-info "Operació desconeguda" {:opcio opcio})))))
