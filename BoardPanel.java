package battleships.gui.battleships.gui;

import battleships.AbstractPlayer;
import battleships.Board;
import battleships.gui.BoardButton;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class BoardPanel extends JPanel {
  
    private Board board = null;
        private BoardButton[][] squares = null;
            
                public BoardPanel(final AbstractPlayer player, GamePanel gamePanel) {
                  super(new GridLayout(((Component) player.getBoard).getHeight(), ((Component) player.getBoard).getWidth()));
                  
                  setBorder(BorderFactory.createTitledBorder(player.getName()));
            
                  this.board = player.getBoard();
              this.squares = new BoardButton[board.getHeight()][board.getWidth()];
      for (int y = 0; y < this.squares.length; y++) {
        final int finalY = y;
        for (int x = 0; x < this.squares[y].length; x++) {
          final int finalX = x;
          final BoardButton button = new BoardButton(board.getSquare(x, y));     
          button.addActionListener((ev)->handleButton(finalX,finalY));          
          this.squares[y][x] = button;
          add(button);
        }
      }
    }

    public BoardPanel(Board board2) {
          //TODO Auto-generated constructor stub
        }
    
        public BoardButton getBoardSquareComponent(final int x, final int y) {
        return this.squares[y][x];
      }
    
    
    
        private void handleButton(final int x, final int y) {
          if (!this.board.getSquare(x,y).isTried()) {
            System.out.println( "Player clicked " + x + ", " + y);
          }
        }
    
    
    
        public void setShowShips(final boolean showShips) {
          for (int y = 0; y < this.squares.length; y++) {
            for (int x = 0; x < this.squares[y].length; x++) {
              this.squares[y][x].setShowShips(showShips);
            }
          }
        }
          @Override
        public void setEnabled(final boolean enabled) {
          for (int y = 0; y < this.squares.length; y++) {
            for (int x = 0; x < this.squares[y].length; x++) {
              this.squares[y][x].setEnabled(enabled);
            }
          }
        }
        public static void launch(String[] args) {
          JFrame f = new JFrame();
          f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
          Board board = new Board(15,15);
          BoardPanel bp = new BoardPanel(board);
      f.add(bp);
      f.pack();
      f.setVisible(true);
    }
    public static void main(String[] args) {
      SwingUtilities.invokeLater(() -> launch(args));
    }
  }