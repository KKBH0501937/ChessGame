class Bishop extends Piece{
    boolean isValidMove(Position newPosition){
        // Appeler d'abord la méthode parente pour les limites du plateau
        if (!super.isValidMove(newPosition)) {
            return false;
        }



        if(Math.abs(newPosition.column - position.column) == Math.abs(newPosition.row - position.row)){
            return true;
        }
        else{
            return false;
        }
    }
}