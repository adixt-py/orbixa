package info.openrocket.swing.gui.dialogs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;

import net.miginfocom.swing.MigLayout;
import info.openrocket.swing.gui.components.DescriptionArea;
import info.openrocket.swing.gui.components.StyledLabel;
import info.openrocket.swing.gui.components.StyledLabel.Style;
import info.openrocket.swing.gui.components.URLLabel;
import info.openrocket.swing.gui.util.GUIUtil;
import info.openrocket.swing.gui.util.Icons;
import info.openrocket.core.l10n.Translator;
import info.openrocket.core.startup.Application;
import info.openrocket.core.util.BuildProperties;
import info.openrocket.core.util.Chars;

@SuppressWarnings("serial")
public class AboutDialog extends JDialog {
	
	public final String ORBIXA_URL = "https://orbixa.space/";

	private final Translator trans = Application.getTranslator();
	
	private final String CREDITS = "<html><center>" +
		"<font size=\"+1\"><b>Orbixa Space has been developed by:</b></font><br>" +
		"<br>" +
		"<b>Adixtpy</b> (lead developer & maintainer)<br>" +
		"<br>" +
		"<b>Thank you to all contributors who support the development of Orbixa Space:</b><br>" +
		href("https://orbixa.space/", true, true) + "<br>" +
		"<br>" +
		"<b>Orbixa Space utilizes the following libraries:</b><br>" +
		"<br>" +
		"FlatLaf" + href("https://github.com/JFormDesigner/FlatLaf", true, true) + "<br>" +
		"MiG Layout" + href("http://www.miglayout.com", true, true) + "<br>" +
		"JFreeChart" + href("http://www.jfree.org/jfreechart", true, true) + "<br>" +
		"iText" + href("http://www.itextpdf.com", true, true) + "<br>" +
		"exp4j" + href("http://projects.congrace.de/exp4j/index.html", true, true) + "<br>" +
		"JOGL" + href("http://jogamp.org/jogl/www", true, true) + "<br>" +
		"Guava" + href("https://github.com/google/guava", true, true) + "<br>" +
		"Gson" + href("https://github.com/google/gson", true, true) + "<br>" +
		"SQLite JDBC" + href("https://github.com/xerial/sqlite-jdbc", true, true) + "<br>" +
		"RSyntaxTextArea" + href("http://bobbylight.github.io/RSyntaxTextArea", true, true) + "<br>" +
		"Lucide Icons" + href("https://lucide.dev", true, true) + "<br>" +
		"<br>" +
		"<b>Orbixa Space databases:</b><br>" +
		"Rocket Motor Data" + href("https://www.thrustcurve.org", true, true) +
		"</center></html>";

	private String href(String url, boolean delimiters, boolean leadingSpace) {
		return (leadingSpace ? " " : "") + (delimiters ? "(" : "") + "<a href=\"" + url + "\">" + url + "</a>" + (delimiters ? ")" : "");
	}
	
	public AboutDialog(JFrame parent) {
		super(parent, true);
		
		final String version = BuildProperties.getVersion();
		final String copyrightYear = BuildProperties.getCopyrightYear();
		
		JPanel panel = new JPanel(new MigLayout("fill"));
		JPanel sub;
		
		
		// Orbixa Space logo
		panel.add(new JLabel(Icons.loadImageIcon("pix/icon/icon-128.png", "Orbixa Space")), "top");
		
		
		// Orbixa Space version info + copyright
		sub = new JPanel(new MigLayout("fill"));
		
		sub.add(new StyledLabel("Orbixa Space", 20), "ax 50%, growy, wrap para");
		sub.add(new StyledLabel(trans.get("lbl.version").trim() + " " + version, 3), "ax 50%, growy, wrap rel");
		String copyright = String.format("Copyright %c 2007-%s Adixtpy and contributors", Chars.COPY, copyrightYear);
		sub.add(new StyledLabel(copyright), "ax 50%, growy, wrap para");
		
		sub.add(new URLLabel(ORBIXA_URL), "ax 50%, growy, wrap para");
		panel.add(sub, "grow, pushx");
		
		
		// Translation information (if present)
		String translation = trans.get("lbl.translation").trim();
		String translator = trans.get("lbl.translator").trim();
		String translatorWebsite = trans.get("lbl.translatorWebsite").trim();
		String translatorIcon = trans.get("lbl.translatorIcon").trim();
		
		if (translator.length() > 0 || translatorWebsite.length() > 0 || translatorIcon.length() > 0) {
			sub = new JPanel(new MigLayout("fill"));
			
			sub.add(new StyledLabel(translation, Style.BOLD), "ax 50%, growy, wrap para");
			
			if (translatorIcon.length() > 0) {
				sub.add(new JLabel(Icons.loadImageIcon("pix/translators/" + translatorIcon, translator)),
						"ax 50%, growy, wrap para");
			}
			if (translator.length() > 0) {
				sub.add(new JLabel(translator), "ax 50%, growy, wrap rel");
			}
			if (translatorWebsite.length() > 0) {
				sub.add(new URLLabel(translatorWebsite), "ax 50%, growy, wrap para");
			}
			
			panel.add(sub);
		}
		
		
		DescriptionArea info = new DescriptionArea(5);
		info.setText(CREDITS);
		info.setTextFont(UIManager.getFont("Label.font"));
		panel.add(info, "newline, width 10px, height 250lp, pushy, grow, spanx, wrap para");
		
		
		//Close button
		JButton close = new JButton(trans.get("button.close"));
		close.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				AboutDialog.this.dispose();
			}
		});
		panel.add(close, "spanx, right");
		
		this.add(panel);
		this.setTitle("Orbixa Space " + version);
		this.pack();
		this.setLocationRelativeTo(parent);
		
		GUIUtil.setDisposableDialogOptions(this, close);
	}
}
