import java.awt.*;
import javax.swing.*;

public class Television extends JFrame {
	
	public Television(String title) {
		super(title);
		TelevisionComponents();
		setSize(600,400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public void TelevisionComponents() {
		BarPanel bar = new BarPanel();
		JButton screen = new JButton();
		setLayout(new BorderLayout());
		add(screen, BorderLayout.CENTER);
		add(bar, BorderLayout.SOUTH);
	}
}