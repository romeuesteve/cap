(ns first-class.Y93083)

(defn power [x p]
  (reduce * 1 (for [_ (range p)] x)))

(defn my-count [lst]
  (reduce + 0 (for [_ lst] 1)))

(defn average [lst]
  (/ (reduce + 0 lst) (count lst)))

(defn build-palindrome [lst]
  (concat (reduce conj '() lst) lst))

(defn odds-n-evens [lst]
  (map sequence
        (reduce (fn [[odds evens] x]
                  (if (odd? x)
                    [(conj odds x) evens]
                    [odds (conj evens x)]))
                [[] []]
                lst)))


(defn remove-list [x y]
  ( (reduce (fn [acc elem]
            (if (some #(= elem %) y)
              acc
              (conj acc elem)))
          []
          x)))