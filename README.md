# Lab2_PP
Problemele de la tema din laboratorul 2 PP 

Problema 1
Am realizat un program care afiseaza string urile care au aceeasi suma de control dupa o formula polinomiala.
Am realizat un context polyglot, pentru care am definit o lista de string uri in JavaScript. Parcurg elementele listei si le transform in litere mari, conform cerintei din laborator. Pentru fiecare string este apelata functia in Python care calculeaa suma de control. Suma de control este calculata cu ajutorul codului ASCII, ord(ch) si aplicand polinomul i^4+i^2+1, cele doua fiind inmultite, i fiind pozitia carcaterului in sir. Inainte sunt eliminate prima si ultima litera din string. Rezultatele sunt stocate intr un HashMap pentru a fi mai eficient si usor de gasit cand trebuie afisate cuvintele cu aceeasi suma de control. Cheia este data de suma de control returnata de functie, iar valorile sunt listele de cuvinte care produc Hashmap ul. 

Problema 2
Am realizat un program care afiseaza o regresie liniara pentru niste date citite dintr un fisier.
Am realizat citirea cu ajutorul unui Scanner. Am citit datele(punctele) dintr un fisier, in acest caz dataset.txt si le am pus in 2 liste diferite, unul pentru coordonata x, iar altul pentru y. Am citit de la tastatura numele imaginii, locul unde trebuie sa fie salvata si culoarea punctelor din grafic. Datele sunt transmise in Python, adica x, y, calea catre fisier si culoarea punctelor. Python se ocupa de prelucrarea datelor cu ajutorul importurilor numpy si matplotlib. Cu ajutorul lui numpy si a functiei polyfit se face regresia liniara, adica de ordinul 1, y=m*x+b, iar cu ajutorul lui matplotlib este permisa afisarea punctelor si a graficului. Afisarea imaginii este realizata astfel incat sa se deschida pe ecran, fara a necesita cautare.

Problema 3
Am realizat un program care afiseaza repartitia binomiala si probabilitatea de a exista x pajure din n aruncari.
Am creat un context polyglot,iar apoi am citit doua numere prin intermediul unei functii Python care returneza un string cu cele doua numere. Acest string l am editat pentru a contine doar cele doua numere, fara acea structura de tuplu specifica Python. Ulterior am apelat o alta functie in Python pentru a calcula repartitia binomiala. Am avut nevoie de un import pentru math, pentru a putea calcula combinarile. Probabilitatea de a fi pajura este de 0.5, iar apoi am aplicat formula probabilitatii binomiale pentru fiecare element care este mai mic sau egal cu numarul de pajure cautate. Am facut suma acestor rezultatea pentru a o calcula pe cea finala, aceasta fiind probabilitatea de a exista x pajure din n incercari.
