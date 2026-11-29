package Minesweeper.logic;

import javax.swing.Timer;

public class GameTimer {
    private int seconds;
    private Timer timer;

    public GameTimer(){
        seconds = 0;

        timer = new Timer(1000, e ->{
            seconds++;
        });
    }

    public void start(){
        timer.start();
    }

    public void stop(){
        timer.stop();
    }

    public void reset(){
        timer.stop();
        seconds = 0;
    }

    public int getSeconds(){
        return seconds;
    }

    public String getFormattedTime(){
        int minutes = seconds/60;
        int remainingSeconds = seconds%60;

        return String.format("%02d:%02d", minutes, remainingSeconds);
    }
}
