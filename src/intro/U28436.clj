(ns intro.U28436)

#_{:clojure-lsp/ignore [:clojure-lsp/unused-public-var]}
(defn abs-value [x]
  (if (neg? x)
    (- 0 x)
    x))

#_{:clojure-lsp/ignore [:clojure-lsp/unused-public-var]}
(defn power1 [x p]
  (if (< p 1)
    1
    (*' x (power1 x (dec p)))))

#_{:clojure-lsp/ignore [:clojure-lsp/unused-public-var]}
(defn power2 [x p]
  (loop [i p acc 1]
    (if (= i 0)
      acc
      (let [d (dec i)]
        (recur d (*' acc x))))))

#_{:clojure-lsp/ignore [:clojure-lsp/unused-public-var]}
(defn prime? [n]
  (if (<= n 1)
    false
    (loop [i 2]
      (cond (> (* i i) n) true
            (zero? (mod n i)) false
            :else (recur (inc i)))
    )
  )
)