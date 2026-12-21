package chess;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import chessmod.common.dom.model.chess.Move;
import chessmod.common.dom.model.chess.Point;
import chessmod.common.dom.model.chess.Side;
import chessmod.common.dom.model.chess.board.Board;
import chessmod.common.dom.model.chess.board.BoardFactory;
import chessmod.common.dom.model.chess.piece.Bishop;
import chessmod.common.dom.model.chess.piece.InvalidMoveException;
import chessmod.common.dom.model.chess.piece.Piece;

class TestPawnBlocked {
    // Black moves first. Black's pawn on (3, 6) is blocked by a white bishop
    // on (3, 5) and can capture the white bishop on (4, 5). Neither bishop
    // gives check, so only the pawn rules decide which moves are allowed.
    private Board blockedPawnBoard() {
        Board board = BoardFactory.createBoard();
        board.setPiece(new Bishop(Point.create(3, 5), Side.WHITE), Point.create(3, 5));
        board.setPiece(new Bishop(Point.create(4, 5), Side.WHITE), Point.create(4, 5));
        return board;
    }

    @Test
    void blockedPawnCannotDoubleAdvanceEvenWithCaptureAvailable() throws InvalidMoveException {
        Board board = blockedPawnBoard();
        Piece pawn = board.pieceAt(3, 6);
        Set<Move> moves = pawn.getAllowedMoves(board);

        assertTrue(moves.contains(Move.create(Point.create(3, 6), Point.create(4, 5))));
        assertFalse(moves.contains(Move.createPawnDoubleAdvance(Point.create(3, 6), Point.create(3, 4))));
        assertThrows(InvalidMoveException.class,
                () -> board.moveSafely(Move.createPawnDoubleAdvance(Point.create(3, 6), Point.create(3, 4))));
        assertNull(board.pieceAt(3, 4));
    }
}
