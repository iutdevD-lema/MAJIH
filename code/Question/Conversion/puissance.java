class puissance extends Program{
        void douze() {
        int base = random(2, 10);
        int puissance = random(1, 12);
        int motDePasse = (int) Math.pow(base, puissance);

        println("Hacke ce mot de passe !");
        println("Mon copain a utilisé les puissances de " + base + " et s'est arrêté à la 12e puissance.");

        while (true) {
            int read = readInt("Quel est le mot de passe ? ");

            if (read == motDePasse) {
                println("Bravo ! Tu as trouvé !");
                break;
            } else {
                println("Incorrect ! Réessaie.");
            }
        }
    }
}





/* 2. Mémorisation des puissances de 2
Requête humaine :

« Je veux hacker ce mot de passe. »

Le joueur doit restituer les puissances de 2 jusqu'à 2048.

Séquence attendue :

2 - 4 - 8 - 16 - 32 - 64 - 128 - 256 - 512 - 1024 - 2048 - 4096

Le joueur doit restituer la séquence sans erreur. */