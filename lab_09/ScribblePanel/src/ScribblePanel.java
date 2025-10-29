import javax.swing.*; import java.awt.*; import java.awt.event.*;
public class ScribblePanel extends JPanel implements MouseListener, MouseMotionListener{
	int x;
	int y;
	ScribblePanel(){
		this.addMouseListener(this);
		this.addMouseMotionListener(this);
	}
	@Override
	public void mouseDragged(MouseEvent e) {
		Graphics g = getGraphics();
		if(e.getModifiersEx()==InputEvent.BUTTON1_DOWN_MASK) {
			g.setColor(Color.black);
			g.drawLine(x, y, e.getX(), e.getY());
		}
		if(e.getModifiersEx() == InputEvent.BUTTON3_DOWN_MASK){
			g.setColor(getBackground());
			g.fillOval(x-10, y-10, 20, 20);
		}
		x = e.getX();
		y = e.getY();
		
	}
	@Override
	public void mouseMoved(MouseEvent e) {
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		super.paintComponent(getGraphics());
	}
	@Override
	public void mousePressed(MouseEvent e) {
		x = e.getX();
		y = e.getY();
	}
	@Override
	public void mouseReleased(MouseEvent e) {
	}
	@Override
	public void mouseEntered(MouseEvent e) {
	}
	@Override
	public void mouseExited(MouseEvent e) {
	}
	public static void main(String[] args) {
		JFrame frame = new JFrame("Scribble Panel");
		ScribblePanel sp = new ScribblePanel();
		frame.add(sp, BorderLayout.CENTER); //add the object into CENTER of JFrame
		frame.setSize(300, 300); //set a frame's resolution
		frame.setLocationRelativeTo(null); //set a location at center the frame
		frame.setVisible(true); //set visible
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //set default Close Operation
	}
}
