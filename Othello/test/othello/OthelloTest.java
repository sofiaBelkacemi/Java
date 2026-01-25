package othello;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import othello.util.Color;
import othello.util.Directions;
import othello.util.Player;
import othello.util.Pawn;
import othello.util.Position;
import othello.OthelloGame;


import othello.Board;



public class OthelloTest{

  
        //tests sur Pawn
    @Test
    public void colorOfPawnisCorrectAtCreation(){
        Pawn pawn= new Pawn(Color.WHITE);
        assertEquals(Color.WHITE,pawn.getColor());
    }



    @Test 
    public void changeOfColorIsCorrect(){
        Pawn pawn = new Pawn(Color.WHITE);
        pawn.changeColor();
        assertEquals(Color.BLACK,pawn.getColor());
        pawn.changeColor();
        assertEquals(Color.WHITE,pawn.getColor());

    }
    
    //tests sur Position
    @Test
    public void placePawnOk(){
        Pawn p=new Pawn(Color.BLACK);
        Position pos=new Position(1,1);
        assertTrue(pos.isEmpty());
        pos.placePawn(p);
        assertSame(p,pos.getPawn());
        assertFalse(pos.isEmpty());
    }

    public void flipPawnIsCorrect(){
        Pawn p1=new Pawn(Color.BLACK);
        Pawn p2=new Pawn(Color.WHITE);
        Position pos1=new Position(1,1);
        Position pos2=new Position(1,1);

        pos1.placePawn(p1);
        pos2.placePawn(p2);
        Color c=pos1.getPawn().getColor();
        assertEquals(Color.BLACK,c);
        pos1.flipPawn();
        assertEquals(pos1,pos2);

    }


    // tests sur board
    @Test
    public void putPawnAtOk(){
        Board board =new Board();
        Position pos= new Position(1,2);
        Pawn pawn = new Pawn(Color.WHITE);

        try{
            board.putPawnAt(pos,pawn);
            assertFalse(board.isEmpty(pos));
            assertSame(pawn,board.getPawnAt(pos));
        }
        catch(InvalidPositionException e){
            fail();
        }
        

    }

    @Test
    public void putPawnNotOk(){
        Board board =new Board();
        Position pos= new Position(-1,-2);
        Pawn pawn = new Pawn(Color.BLACK);
        assertThrows(InvalidPositionException.class,()->{board.putPawnAt(pos,pawn);});
    }



    @Test 
    public void IncreaseDecreaseNbrPawnAreCorrect(){
        Board board =new Board();
        int nbrWhite = board.getNbrPawnWhite();
        board.increaseNbrPawn(Color.WHITE);
        assertEquals(nbrWhite+1,board.getNbrPawnWhite());
        board.decreaseNbrPawn(Color.WHITE);
        assertEquals(nbrWhite,board.getNbrPawnWhite());

    }

    @Test 
    public void applyConsequenceIsCorrect(){
        OthelloGame game =new OthelloGame();
        Board b = game.getBoard();
        Position pos= new Position(2,3);
        Position pos2= new Position(3,3);

        Pawn pawn = new Pawn(Color.BLACK);
        game.applyConsequence(Color.BLACK,pos);
        assertEquals(b.getPawnAt(pos2),pawn);
    }


    @Test
    public void playAtPositionIsCorrect(){
        OthelloGame game =new OthelloGame();
        Board b =game.getBoard();
        Position pos= new Position(2,3);
        Pawn pawn = new Pawn(Color.BLACK);
        try{
             game.playAtPosition(pos, pawn);
             assertEquals(4,b.getNbrPawnBlack());
             assertEquals(1,b.getNbrPawnWhite());
             assertFalse(b.isEmpty(pos));
            

        }
        catch(InvalidPositionException e){
            fail();
        }
    } 

    

    @Test 
    public void  isValidIsCorrect(){
        OthelloGame game =new OthelloGame();
        Position pos1= new Position(2,3);
        Position pos2=new Position(1,1);
        Position pos3=new Position(4,2);
        Color c = Color.BLACK;

        assertTrue(game.isValid(pos1,c));
        assertFalse(game.isValid(pos2,c));
        assertFalse(game.isValid(pos3,c));



    }








}