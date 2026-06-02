package org.come.mouslisten;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import javax.swing.BorderFactory;

import org.come.Frame.RaceChangeMainJframe;
import org.come.Jpanel.RaceChangeMainJpanel;
import org.come.until.ControlNpcXmlUntil;

import com.tool.tcp.SpriteFactory;

public class ChoseRoleChangeMouslisten implements MouseListener {

	private int index;
	// private int role;// 0:人 1:魔 2:仙 3:鬼
	// private int type;// 0:转换种族 1:人物转生

	private BigDecimal species_id;// 表格中放置这个人物的基础信息
	private String species_intro; // 表格中放置这个任务的基础简介

	public ChoseRoleChangeMouslisten(int index) {

		// this.role = role;
		this.index = index;

	}

	@Override
	public void mousePressed(MouseEvent e) {
		RaceChangeMainJpanel roleMetempsychosisJpanel = RaceChangeMainJframe.getRaceChangeMainJframe().getRaceChangeMainJpanel();
		for (int i = 0; i < roleMetempsychosisJpanel.getChangeLabelKuang().length; i++) {
			if (i == index) {
				roleMetempsychosisJpanel.getChangeLabelKuang()[i].setBorder(BorderFactory.createLineBorder(Color.red));
				// 将这个人物的species_id存起来
				roleMetempsychosisJpanel.setSpecies_id(species_id);
				roleMetempsychosisJpanel.textArea.setText(species_intro);
				roleMetempsychosisJpanel.setRolePart1(SpriteFactory.createPart(species_id.toString(), 9, 1, null));
				roleMetempsychosisJpanel.setRolePart2(SpriteFactory.createPart(species_id.toString(), 5, 1, null));
			} else {
				roleMetempsychosisJpanel.getChangeLabelKuang()[i].setBorder(BorderFactory.createEmptyBorder());
			}
		}
		ControlNpcXmlUntil.setSpeciesId(species_id + "");

	}

	@Override
	public void mouseClicked(MouseEvent e) {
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

	public BigDecimal getSpecies_id() {
		return species_id;
	}

	public void setSpecies_id(BigDecimal species_id) {
		this.species_id = species_id;
	}

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}

	public String getSpecies_intro() {
		return species_intro;
	}

	public void setSpecies_intro(String species_intro) {
		this.species_intro = species_intro;
	}

}
