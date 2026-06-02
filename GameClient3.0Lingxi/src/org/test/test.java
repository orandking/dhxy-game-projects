package org.test;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.DelimiterBasedFrameDecoder;
import io.netty.handler.codec.Delimiters;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.timeout.IdleStateHandler;
import org.come.bean.LoginUserBean;
import org.come.bean.UserTable;
import org.come.socket.Agreement;
import org.come.socket.GameClientHandler;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class test {
   static List<UserTable> userTables=new ArrayList<>();
    public static void main(String[] args) throws InterruptedException {
        UserTable u1=new UserTable();
        u1.setUsername("z313611232");
        u1.setUserpwd("313611232");
        u1.setUser_id(new BigDecimal(3));
        UserTable u2=new UserTable();
        u2.setUsername("c313611232");
        u2.setUserpwd("313611232");
        u2.setUser_id(new BigDecimal(4));
        userTables.add(u1);
        userTables.add(u2);

        Iterator<UserTable> iterator = userTables.iterator();
//        while (iterator.hasNext()){
        for(int i=0;i<userTables.size();i++){
            int ii=i;
            new Thread(() -> {
                try {
                    Bootstrap bootstrap = new Bootstrap();
                    NioEventLoopGroup workGroup = new NioEventLoopGroup();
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
                                    p.addLast(new GameClientHandler());
                                }
                            });
                    bootstrap.option(ChannelOption.RCVBUF_ALLOCATOR, AdaptiveRecvByteBufAllocator.DEFAULT);
                    bootstrap.option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT);
                    ChannelFuture future = bootstrap.connect("127.0.0.1", 7100);
                    SendMessageUntil.gameServerKey = "127.0.0.1"+"|"+7100;
                    Channel channel = future.channel();
                    LoginUserBean loginUserBean1 = new LoginUserBean();
                    System.out.println("==="+ii);
                    UserTable next = userTables.get(ii);
                    loginUserBean1.setUsername(next.getUsername());// 设置用户名
                    loginUserBean1.setPassword(next.getUserpwd());// 设置密码
                    String mesage1 = Agreement.getAgreement().LoginAgreement(GsonUtil.getGsonUtil().getgson().toJson(loginUserBean1));
                    channel.writeAndFlush(mesage1 + "\n");
                    String sendmes1 = Agreement.getAgreement().enterGameAgreement(next.getUser_id().toString());
                    channel.writeAndFlush(sendmes1 + "\n");
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }

//        }
    }
}
