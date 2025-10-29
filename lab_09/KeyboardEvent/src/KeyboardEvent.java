import javax.swing.*; import java.awt.*; import java.awt.event.*;
public class KeyboardEvent extends JPanel implements KeyListener{
	String text = "";
	KeyboardEvent(){
		this.addKeyListener(this);
		this.setFocusable(true);
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setFont(new Font("SansSerif", Font.BOLD, 50));
		g.setColor(Color.blue);
		g.drawString(text,0,100);
	}
	public void keyTyped(KeyEvent e) {
		text = text + Character.toString(e.getKeyChar());
		repaint();
	}
	public void keyPressed(KeyEvent e) {
	}
	public void keyReleased(KeyEvent e) {
	}
	public static void main(String[] args) {
		JFrame frame = new JFrame("My Keyboard Event");
		KeyboardEvent key = new KeyboardEvent();
		frame.add(key); //add add the object into the frame
		frame.setSize(800, 300); //set a frame's resolution
		frame.setLocationRelativeTo(null); //set a location at center the frame
		frame.setVisible(true); //set visible
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //set default Close
	}
}
