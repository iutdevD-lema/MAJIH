class setting extends Program{
        void command(){
        String selct_skill = null;
        String selct_difficuty = null;
        
    }

    void difficulty(){
        String difficulty_selct = readstring();
        String difficulty = null;
        while (true){
            if (difficulty_selct.equals("facile")) {
                difficulty = "facile";
                break;

            } else if (difficulty_selct.equals("moyen")) {
                difficulty = "moyen";
                break;

            } else if (difficulty_selct.equals("difficile")) {
                difficulty = "difficile";
                break;

            } else {
                System.out.println("Difficulté non valide. Veuillez réessayer.");
                difficulty_selct = readstring();
            }
        }
    }
}