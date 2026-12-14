package epsilon.visual.panels;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import epsilon.controller.GameStateManager;
import epsilon.controller.gameState.game4.RAMVirusState;

public class VirusPanel extends GraphicPanel{
    public VirusPanel(){
        super();
        panelWidth = 640;
        panelHeight = 480;
        panelScale = 1;
        setPreferredSize(new Dimension(panelWidth * panelScale, panelHeight * panelScale));
        setFocusable(true);
		requestFocus();
    }
    @Override
    protected void init() {

		image = new BufferedImage(panelWidth, panelHeight, BufferedImage.TYPE_INT_RGB);
		g2d = (Graphics2D) image.getGraphics();

		running = true;

		gsm = new GameStateManager();
        gsm.addGameState(new RAMVirusState(gsm));
        gsm.setState(0);
	}
}