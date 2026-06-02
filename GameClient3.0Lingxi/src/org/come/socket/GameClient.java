package org.come.socket;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.DelimiterBasedFrameDecoder;
import io.netty.handler.codec.Delimiters;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.timeout.IdleStateHandler;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;

import org.come.until.AESUtil;
import org.come.until.CreateTextUtil;
import org.come.until.Util;

import com.gl.util.Hahahaha;
import com.gl.util.Xy2Util;

import javax.swing.*;

public class GameClient {
	//TODO 客户端版本号 对应服务端配置文件两端不一致则不允许登录
	public static String VERSION = "version-28.5";
//	public static String VERSION = "version3320";
	public static String BT = "天启部落";
	public static String atid;//注册码
	public static String userid;
	public static int lianhua = 0;
	public static boolean ff=false;
	private NioEventLoopGroup workGroup = new NioEventLoopGroup();
	private Channel channel;
	private Bootstrap bootstrap;
	public static String[] potAndIpStrings;
	// 私密钥匙
	private static String privateStr;
	public static BigDecimal tempreId;

    /** zrikka 2020-0414 */
    public static String username;
    public static String userpasw;
    private String ip;// netty ip
    private int port;// netty 端口
    private String serverType;// 服务器类型
    /******/
	public static int roleType=1; //新旧素材切换 1 旧  313611232
	public static int quanpin=0; //全屏法术切换 1 开  313611232
	/** Mac地址 */
	public static String Mac;
	//回合操作提示
	public static boolean isTiShi=true;
	/** 断线重连信息 */
	public static String DXCL = null;
	public GameClient(String ip, int port, String serverType) {
		this.ip = ip;
		this.port = port;
		this.serverType=serverType;
	}
	public GameClient() {
		this.ip = "127.0.0.1";
		this.port = 7100;
	}
	/** zrikka 2020-0414 */
    public GameClient(String ip,int port) {
		this.ip = ip;
		this.port = port;
    }
	public static String getPrivateStr() {

    	if(2==2){

		}
		return privateStr;
	}

	public static void setPrivateStr(String privateStr) {
		GameClient.privateStr = privateStr;
	}

	public void start() {
		try {
			bootstrap = new Bootstrap();
			bootstrap.option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT);// 0拷贝
			bootstrap.group(workGroup).channel(NioSocketChannel.class).option(ChannelOption.SO_KEEPALIVE, true)
					.handler(new ChannelInitializer<SocketChannel>() {
						@Override
						protected void initChannel(SocketChannel socketChannel) throws Exception {
							ChannelPipeline p = socketChannel.pipeline();
							// 以("\n")为结尾分割的 解码器
							p.addLast("framer",
									new DelimiterBasedFrameDecoder(Integer.MAX_VALUE, Delimiters.lineDelimiter()));
							// 字符串解码和编码
							p.addLast("decoder", new StringDecoder(Charset.forName("utf-8")));
							p.addLast("encoder", new StringEncoder(Charset.forName("utf-8")));
							p.addLast(new IdleStateHandler(0, 30, 0, TimeUnit.SECONDS));
							p.addLast(new GameClientHandler(GameClient.this));
						}
					});
			bootstrap.option(ChannelOption.RCVBUF_ALLOCATOR, AdaptiveRecvByteBufAllocator.DEFAULT);
			bootstrap.option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT);
			doConnect();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	// 初始化次数
	int a = 0;
	protected void doConnect() throws Exception {
		if (channel != null && channel.isActive()) {
			return;
		}
		SendMessageUntil.gameServerKey = ip+"|"+port;
		ChannelFuture future = bootstrap.connect(ip, port);
		future.addListener(new ChannelFutureListener() {
			@Override
			public void operationComplete(ChannelFuture futureListener) throws Exception {
				if (futureListener.isSuccess()) {
					// 重置次数
					a = 0;
					GameClient.this.channel = futureListener.channel();
					/** zrikka 2020 0414 **/
                    if ("login".equals(serverType)) {
                        return;
                    }
                    /**********/
					// 进行断线重新连接
					if (DXCL != null) {
						System.err.println("断线重新连接");
						try {
							Thread.sleep(100 + Util.random.nextInt(40) * 50);
						} catch (Exception e) {
							// TODO: handle exception
						}
						// 设置返回服务器的信息
						String serverMes = Agreement.getAgreement().enterGameAgreement(DXCL);
						GameClient.this.channel.writeAndFlush(serverMes + "\n");
					}
				} else {
					futureListener.channel().eventLoop().schedule(new Runnable() {
						@Override
						public void run() {
							try {
								// 重连超过30次关闭游戏
								if (a <= 30) {
									a++;
									doConnect();
								} else {
									System.exit(0);
								}
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
					}, 10, TimeUnit.SECONDS);
				}
			}
		});
	}

	/**
	 * 服务器ip和端口类
	 * 
	 * @throws Exception
	 */
	public static String[] getServerIpAndPort() throws Exception {
//		Mac = getLocalMac();
		// 128位公钥
		String str = AESUtil.AESJDKDncode(CreateTextUtil.getContent("resource/other/opacity-inif.pat"),
				">LA~h4FNKPMJW077jxO");
		privateStr = AESUtil.AESJDKDncode(CreateTextUtil.getContent("resource/other/opacity-selfinif.pat"), str);
		String msg1 = AESUtil.AESJDKDncode(CreateTextUtil.getContent("resource/other/init.txt"), privateStr);
		String mes1[] = msg1.toString().split(";");
		int sum = Integer.parseInt(mes1[0].split("=")[1]);
		String portAndIp[] = new String[(sum) * 8];
		for (int i = 0; i < portAndIp.length; i++) {
			if (i + 1 < mes1.length) {
				portAndIp[i] = mes1[i + 1].split("=")[1];
			}
		}
		// for (int i = 0; i < 8; i++) {
		// portAndIp[portAndIp.length-8+i]=portAndIp[i];
		// }
		// portAndIp[portAndIp.length-8]="联赛区";
		// portAndIp[portAndIp.length-7]="103.27.6.34";
		// portAndIp[portAndIp.length-6]="7101";
		return portAndIp;
	}

	/** 转区格式 */
//	public static void ChangeServer(int i) {
//		String portAndIp[] = new String[8];
//		for (int j = 0; j < 8; j++) {
//			portAndIp[j] = potAndIpStrings[i * 8 + j];
//		}
//		potAndIpStrings = portAndIp;
//		int qid = Integer.parseInt(potAndIpStrings[5]);
//		if (qid >= 21300 && qid <= 21399) {
//			potAndIpStrings[1] = "125.77.188.182";
//		} else if ((qid >= 21200 && qid <= 21299) || (qid >= 21000 && qid <= 21099)) {
//			potAndIpStrings[1] = "125.77.188.182";
//		} else if ((qid >= 10000 && qid <= 21299)) {
//			potAndIpStrings[1] = "125.77.188.182";
//		} else if ((qid >= 21400 && qid <= 21499)) {
//			potAndIpStrings[1] = "110.43.196.183";
//		} else if ((qid >= 21500)) {
//			potAndIpStrings[1] = "218.244.156.173";
//		}
//	}

	/** 获取mac地址 */
	public  static String getLocalMac() throws Exception {
		// TODO Auto-generated method stub
		// 获取网卡，获取地址
		InetAddress ia = InetAddress.getLocalHost();
		byte[] mac = NetworkInterface.getByInetAddress(ia).getHardwareAddress();
		StringBuffer sb = new StringBuffer("");
		for (int i = 0; i < mac.length; i++) {
			if (i != 0) {
				sb.append("-");
			}
			// 字节转换为整数
			int temp = mac[i] & 0xff;
			String str = Integer.toHexString(temp);
			if (str.length() == 1) {
				sb.append("0" + str);
			} else {
				sb.append(str);
			}
		}
		return sb.toString().toUpperCase();
	}
	public String getIp() {
		return ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
	}
	public int getPort() {
		return port;
	}
	public void setPort(int port) {
		this.port = port;
	}
	
	
	
	
	
	
	
//	public static void main(String[] args) {
//		GameClient client = new GameClient();
//		client.ip = "47.100.168.189";
//		client.port = 7105;
//		client.start();
//		try {
//			Thread.sleep(5000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		new Hahahaha().shuashuashua("qweqwe123","23");
//	}
	
	
	
}