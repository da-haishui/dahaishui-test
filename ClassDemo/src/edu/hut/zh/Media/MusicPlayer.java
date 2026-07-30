package edu.hut.zh.Media;

public class MusicPlayer extends MediaPlayer {
    @Override
    public void play() {
        System.out.println("听歌");
    }

    @Override
    public void pause() {
        System.out.println("暂停");
    }

    @Override
    public void stop() {
        System.out.println("停止");
    }
}
