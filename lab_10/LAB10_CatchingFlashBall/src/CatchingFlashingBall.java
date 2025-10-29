import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.util.Random;
public class CatchingFlashingBall extends JPanel{
	Timer timer = new Timer(1000,new TimerListener());
	int x = 100;
	int y = 100;
	CatchingFlashingBall(){
		timer.start();
		this.addMouseListener(new Catcher());
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		this.setBackground(Color.black);
		g.setColor(Color.orange);
		g.fillOval(x, y, 20, 20);
	}
	public class TimerListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			Random random = new Random();
			x = random.nextInt(getWidth());
			y = random.nextInt(getHeight());
			repaint();
		}
	}
	public class Catcher implements MouseListener{
		public void mouseClicked(MouseEvent e) {
		}
		public void mousePressed(MouseEvent e) {
			int mx = e.getX();
			int my = e.getY();
			double dt = calculateDistance(mx,my,x,y);
			if (dt<=20) {
				timer.stop();
			}
		}
		public void mouseReleased(MouseEvent e) {
		}
		public void mouseEntered(MouseEvent e) {
		}
		public void mouseExited(MouseEvent e) {
		}
	}
	double calculateDistance(int x1, int y1, int x2, int y2) {
		return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
	}
	public static void main(String[] args) {
		JFrame frame = new JFrame();
		frame.add(new CatchingFlashingBall());
		frame.setTitle("My Catching FlashBall");
		frame.setSize(600, 400);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
