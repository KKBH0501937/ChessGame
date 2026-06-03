public class Main {

    public static void main(String[] args){
        try{
            //Définition de la position de départ de la Dame
            Position queenPosition = new Position(1,4);
            Queen queen = new Queen(queenPosition);

            //Tentative d'assignation d'une nouvelle position à la Dame
            Position futurePosition = new Position(4,7);
            if (queen.isValidMove(futurePosition)) {
                System.out.println("Yes, I can move there.");
            }else {
                System.out.println("Nope, can't do this move!");
            }

        } catch (Exception e) {
           System.out.println(e.getMessage());
        }

    }

}
