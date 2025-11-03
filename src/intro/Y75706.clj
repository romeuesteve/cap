(ns intro.Y75706)

(defn build-palindrome [l]
  (concat
   (loop [lst l acc '()]
     (if (empty? lst)
       acc
       (recur (rest lst) (cons (first lst) acc))))
   l))

(defn remove-list [x y]
  (loop [remaining x
         result '()]
    (if (empty? remaining)
      (reverse result)
      (let [head (first remaining)]
        (recur (rest remaining)
               (if (some #(= head %) y)
               result
               (cons head result)))))))

(defn odds-n-evens [l]
  (loop [e '() o '() lst l]
    (if (empty? lst)
      (list (reverse o) (reverse e))
      (let [head (first lst)]
        (if (even? head)
          (recur (cons head e) o (rest lst))
          (recur e (cons head o) (rest lst)))))))

(defn prime-divisors [n]
  (loop [res '() i 2 num n]
    (cond
      (> (* i i) num)
      (reverse (if (> num 1) (cons num res) res))
      (zero? (mod num i))
      (let [num2 (loop [m num]
                   (if (zero? (mod m i))
                     (recur (/ m i))
                     m))]
        (recur (cons i res) (inc i) num2))
      :else
      (recur res (inc i) num))))