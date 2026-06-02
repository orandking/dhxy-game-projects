package org.cbg.panel;

import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class TraslationTableJPanel extends JPanel {
	
	public TraslationTableJPanel() {
		// TODO Auto-generated constructor stub
	}

	public static void TableModel(JTable jTable ,JScrollPane jScrollPane ){
		
		/*
		 * 这里将JScrollPane设置为透明的。
		 * JScrollPane包括两个部分，一个是本身，另一个是中间的viewport
		 * 若只将JScrollPane设置为透明，则只是边缘透明，中间的viewport（也就是容纳表格的地方依然不透明）
		 */
		jScrollPane.setOpaque(false);//将中间的viewport设置为透明
		jScrollPane.getViewport().setOpaque(false);//将JScrollPane设置为透明
		jScrollPane.setBorder(null);
		jScrollPane.setViewportView(jTable);//装在表格
		jTable.setRowHeight(50); //设置列宽
		jTable.setBorder(null);
		
		/*
		 * 将表格设置为透明，表格同样包括表格本身和其中的内容项
		 * 仅仅将表格本身设置为透明也没有用，应该将其中的内容项也设置为透明
		 * 内容项的设置是通过设置渲染器的透明来实现
		 */
		jTable.setOpaque(false);
		jTable.setShowGrid(false);
		DefaultTableCellRenderer render = new DefaultTableCellRenderer(); 
		render.setOpaque(false); //将渲染器设置为透明
		//将这个渲染器设置到fileTable里。这个设置在没有另外专门对column设置的情况下有效
		//若你对某个column特殊指定了渲染器，则对于这个column，它将不调用render渲染器
		//因此为了保证透明，如果你对column额外指定了渲染器，那么在额外的渲染器里也应该设置透明
		jTable.setDefaultRenderer(Object.class,render);
		
		//设置显示范围
		Dimension viewSize = new Dimension(); 
        viewSize.width = jTable.getColumnModel().getTotalColumnWidth(); ; 
        viewSize.height = 10 * jTable.getRowHeight(); 
        jTable.setPreferredScrollableViewportSize(viewSize); 
        
        // 不显示表头
 		// 头部实际上也是一个JTABLE，只有一行而已。
 		JTableHeader header = jTable.getTableHeader();// 获取头部
 		header.setPreferredSize(new Dimension(0, 0));
 		header.setOpaque(false);// 设置头部为透明
 		header.getTable().setOpaque(false);// 设置头部里面的表格透明
	}

}
