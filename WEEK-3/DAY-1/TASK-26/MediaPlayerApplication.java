import java.util.Scanner;

interface MediaPlayer {

    void play();

    void pause();

    void stop();
}

class AudioPlayer implements MediaPlayer {

    String playbackStatus = "Stopped";

    @Override
    public void play() {
        playbackStatus = "Playing";
        System.out.println("Audio is playing...");
    }

    @Override
    public void pause() {
        playbackStatus = "Paused";
        System.out.println("Audio is paused.");
    }

    @Override
    public void stop() {
        playbackStatus = "Stopped";
        System.out.println("Audio is stopped.");
    }
}

class VideoPlayer implements MediaPlayer {

    String playbackStatus = "Stopped";

    @Override
    public void play() {
        playbackStatus = "Playing";
        System.out.println("Video is playing...");
    }

    @Override
    public void pause() {
        playbackStatus = "Paused";
        System.out.println("Video is paused.");
    }

    @Override
    public void stop() {
        playbackStatus = "Stopped";
        System.out.println("Video is stopped.");
    }
}

class OnlineStreamingPlayer implements MediaPlayer {

    String playbackStatus = "Stopped";

    @Override
    public void play() {
        playbackStatus = "Playing";
        System.out.println("Online streaming started...");
    }

    @Override
    public void pause() {
        playbackStatus = "Paused";
        System.out.println("Online streaming paused.");
    }

    @Override
    public void stop() {
        playbackStatus = "Stopped";
        System.out.println("Online streaming stopped.");
    }
}

public class MediaPlayerApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("MEDIA PLAYER APPLICATION");

        System.out.println("\n1. Audio Player");
        System.out.println("2. Video Player");
        System.out.println("3. Online Streaming Player");

        System.out.print("Choose Media Player: ");
        int choice = sc.nextInt();

        MediaPlayer player = null;
        String status = "Stopped";

        if (choice == 1) {
            player = new AudioPlayer();

        } else if (choice == 2) {
            player = new VideoPlayer();

        } else if (choice == 3) {
            player = new OnlineStreamingPlayer();

        } else {
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        int option;

        do {
            System.out.println("\n1. Play");
            System.out.println("2. Pause");
            System.out.println("3. Stop");
            System.out.println("4. Exit");

            System.out.print("Choose Action: ");
            option = sc.nextInt();

            if (option == 1) {
                player.play();
                status = "Playing";

            } else if (option == 2) {
                if (status.equals("Playing")) {
                    player.pause();
                    status = "Paused";
                } else {
                    System.out.println("Media is not currently playing.");
                }

            } else if (option == 3) {
                player.stop();
                status = "Stopped";

            } else if (option == 4) {
                System.out.println("Exiting Media Player...");

            } else {
                System.out.println("Invalid Action!");
            }

            System.out.println("Playback Status: " + status);

        } while (option != 4);

        sc.close();
    }
}