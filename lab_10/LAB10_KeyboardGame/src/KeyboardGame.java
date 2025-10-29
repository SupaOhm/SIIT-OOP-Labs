import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.util.Random;
public class KeyboardGame extends JPanel implements ActionListener, KeyListener{
	Timer timer = new Timer(1000,this);
	char randomchar = 'A';
	char key = '?';
	int score = 0;
	
	KeyboardGame() {
		this.addKeyListener(this);
		this.setFocusable(true);
		timer.start();
	}
	public char getRandomChar(){
		Random random = new Random();
		return (char)(65+random.nextInt(26));
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.black);
		g.setFont(new Font("SansSerif", Font.BOLD, 45));
		g.drawString("Letter: "+randomchar, 75, 75);
		g.drawString("You Typed", 75, 150);
		g.drawString("Your Score = "+score, 75, 225);
		g.setColor(Color.blue);
		g.drawString(""+key, 350, 150);
	}
	public void keyTyped(KeyEvent e) {
		key = Character.toUpperCase(e.getKeyChar());
		if (key == randomchar) {
			score ++;
		}
		repaint();
	}
	public void keyPressed(KeyEvent e) {
	}
	
	public void keyReleased(KeyEvent e) {
	}
	public void actionPerformed(ActionEvent e) {
		randomchar = getRandomChar();
		repaint();
	}
	public static void main(String[] args) {
		JFrame frame = new JFrame();
		frame.add(new KeyboardGame());
		frame.setTitle("My Keyboard Game");
		frame.setSize(500, 300);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
}
