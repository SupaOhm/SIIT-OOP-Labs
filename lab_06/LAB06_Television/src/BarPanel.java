import java.awt.*;
import javax.swing.*;
 
public class BarPanel extends JPanel{
	public BarPanel() {
		setLayout(new BorderLayout());
		JTextField text = new JTextField("Ch 35 Vol 45");
		ControlPanel panel = new ControlPanel();
		add(text, BorderLayout.CENTER);
		add(panel, BorderLayout.EAST);
	}
}