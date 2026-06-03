public class Queen extends Piece {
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
