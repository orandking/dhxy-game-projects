package tab;

import com.main.Main;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.*;


public class ButtonTabComponent extends JPanel{

    private final JTabbedPane pane;
    public ButtonTabComponent(final JTabbedPane pane, boolean close) {
        //设置标签头要水平的，从左向右的排列组件，并且组件的间距为0（横向和纵向）
        super(new FlowLayout(FlowLayout.LEFT, 0, 0));
        if(pane == null)
            throw new NullPointerException("pane can not be null");
        this.pane = pane;
        //不画出panel的边界
        setOpaque(false);
        //创建标签头的文字内容
        JLabel label = new JLabel(){
            //重写方法，返回pane指定位置的名字，这里有点绕，可以好好理解理解
            //为什么不直接设置标签的内容，而是通过重写函数来修改标签内容
            //可能是希望业务逻辑尽量不要散落在外部
            @Override
            public String getText() {
                //可以获得当前panel在tab中的位置
                int i = pane.indexOfTabComponent(ButtonTabComponent.this);
                if(i != -1)
                    //得到当前panel的名字（实际是tab的名字）
                    return pane.getTitleAt(i);
                return null;
            }
        };
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(0,0,0,close?5:0));
        label.setPreferredSize(new Dimension(close?100:20, 26));
        add(label);
        if (close) {
            //创建关闭按钮（就是那个差按键）
            JButton button = new TabButton();
            add(button);
            setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));
        }
        label.setFont(new Font("微软雅黑", close?Font.PLAIN:Font.BOLD, close?12:20));
    }

    private class TabButton extends JButton implements ActionListener{
        public TabButton() {
            //设置按键的大小
            final int size = 17;
            setPreferredSize(new Dimension(size,size));
            //设置按键的提示信息
            setToolTipText("关闭窗口");
            //设置按键的绘制于普通按键相同
            setUI(new BasicButtonUI());
            //不对Button进行填充，就是按键是透明的
            setContentAreaFilled(false);
            //按键不能获得焦点
            setFocusable(false);
            //设置按键的边框为雕刻样式
            setBorder(BorderFactory.createEtchedBorder());
            //系统不自动绘制按键边界（这个边界在鼠标放上去之后才绘制）
            setBorderPainted(false);
            //添加按键点击事件
            addActionListener(TabButton.this);
            //添加鼠标事件（主要是mouseover 和 mouse exit）
            addMouseListener(mouseListener);
        }
        //重写Button的绘制函数
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            //创建一个graphics2D，因为需要在Button上画差
            Graphics2D g2 = (Graphics2D) g.create();
            //设置画笔，宽度为2
            g2.setStroke(new BasicStroke(2));
            //设置画笔颜色
            g2.setColor(Color.BLACK);
            //当鼠标移动到Button上时，画笔为紫色
            if(getModel().isRollover())
                g2.setColor(Color.PINK);
            //绘制差
            int delta = 6;
            g2.drawLine(delta, delta, getWidth() - delta - 1, getHeight() - delta - 1);
            g2.drawLine(getWidth() - delta - 1, delta, delta, getHeight() - delta - 1);
            //释放画笔资源
            g2.dispose();
        }

        @Override
        public void actionPerformed(ActionEvent arg0) {
            //当按键被点击，关闭当前标签页
            int i = pane.indexOfTabComponent(ButtonTabComponent.this);
            if(i != -1) {
                int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to close?");
                if (choice == JOptionPane.YES_OPTION) {
                    Main.tabJFrame.getGames().get(i).destroy();
                    for (Integer integer : Main.tabJFrame.games.keySet()) {
                        if (integer == i) continue;
                        Main.tabJFrame.jTabbedPane.setSelectedIndex(integer);
                        return;
                    }
                }
            }
        }
        private final MouseListener mouseListener = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                //鼠标移入按键，绘制按键边界
                Component c = event.getComponent();
                if(c instanceof AbstractButton)
                    ((AbstractButton)c).setBorderPainted(true);
            }
            @Override
            public void mouseExited(MouseEvent event) {
                //鼠标移出按键，不绘制按键边界
                Component c = event.getComponent();
                if(c instanceof AbstractButton)
                    ((AbstractButton)c).setBorderPainted(false);
            }
        };
    }
}