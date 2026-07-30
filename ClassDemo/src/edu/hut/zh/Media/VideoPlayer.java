package edu.hut.zh.Media;

public class VideoPlayer extends MediaPlayer implements SubtitleSupport, QualityAdjustable {

    @Override
    public void setQuality(int quality) {
        System.out.println("成功设置音质等级:" + quality);
    }

    @Override
    public void showSubtitle() {
        System.out.println("显示字幕");
    }

    @Override
    public void stop() {
        System.out.println("停止播放视频");
    }

    @Override
    public void play() {
        System.out.println("开始播放视频");
    }

    @Override
    public void pause() {
        System.out.println("暂停播放视频");
    }
}
