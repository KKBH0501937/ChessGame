public class Queen extends Piece {


    /**
     * Crée une reine à une position de départ valide sur le plateau.
     * Vérifie que la position fournie respecte les limites du plateau (1-8)
     * avant de l'assigner. Lève une exception si la position est invalide.
     *
     * @param currentPosition la position initiale de la reine sur le plateau
     * @throws Exception si la position est en dehors des limites du plateau
     */

    Queen(Position currentPosition) throws Exception {
        if (super.isValidMove(currentPosition)){
            this.position = currentPosition;
        }else{
            throw new Exception("That piece's start position is not allowed");
        }
    }


    boolean isValidMove(Position newPosition) {


        // Appeler d'abord la méthode parente pour les limites du plateau
        if (!super.isValidMove(newPosition)) {
            return false;
        }

        // Vérifier le mouvement spécifique de la tour (vertical ou horizontal) et du fou (diagonal)
        if ((newPosition.column == position.column || newPosition.row == position.row) || (Math.abs(newPosition.column - position.column) == Math.abs(newPosition.row - position.row))) {
            return true;
        } else {
            return false;
        }
    }

}
