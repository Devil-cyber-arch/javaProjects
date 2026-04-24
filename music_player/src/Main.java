import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

void main() throws IOException{
    Scanner sc=new Scanner(System.in);
    System.out.println("   ______Welcome to java music player______");

    System.out.println("-----------------------------------------------");
    System.out.println("""
                         __________________________________________________
                         |  Quit->Q                                       |
                         |                        o                       |
                         |                     S     n                    |
                         |                        g                       |
                         |                                                |
                         |  Reset->R                                      |
                         |  ------------°-------------------------------- |
                         |                     Play->P                    |
                         |  Previous->B        Stop->S         Next->N    |
                         __________________________________________________
                        """);
    System.out.println("-----------------------------------------------");

    ArrayList<File> files = new ArrayList<>();

//    String filepath0="src/audio.wav";
    String filepath1="src/Rain Rain Go Away - Everet Almond.wav";
    String filepath2="src/O_sona_audio.wav";
    String filepath3="src/dew.wav";
    String filepath4="src/Drama hitavachana.wav";
    String filepath5="src/drums_banging.wav";
    String filepath6="src/ee sundara.wav";
    String filepath7="src/gadilo badilo DJ.wav";
    String filepath8="src/mathu nannovlu.wav";
    String filepath9="src/O baby once again.wav";
    String filepath10="src/say my name.wav";
    String filepath11="src/shape of you.wav";

    String player="";
//    File file0 = new File(filepath0);
//    files.add(file0);
    File file1 = new File(filepath1);
    files.add(file1);
    File file2 = new File(filepath2);
    files.add(file2);
    File file3 = new File(filepath3);
    files.add(file3);
    File file4 = new File(filepath4);
    files.add(file4);
    File file5 = new File(filepath5);
    files.add(file5);
    File file6 = new File(filepath6);
    files.add(file6);
    File file7 = new File(filepath7);
    files.add(file7);
    File file8 = new File(filepath8);
    files.add(file8);
    File file9 = new File(filepath9);
    files.add(file9);
    File file10 = new File(filepath10);
    files.add(file10);
    File file11 = new File(filepath11);
    files.add(file11);

    boolean isPlaying = false;
    AtomicBoolean isSongFinished=new AtomicBoolean(false);

    for (int i=0;i<files.size();i++) {
        try (
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(files.get(i))) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP &&
                        clip.getMicrosecondPosition() >= clip.getMicrosecondLength()) {
                    isSongFinished.set(true);
                    clip.close();
                }
            });
            if(isPlaying){clip.start();}
            while (!(player.equals("N")||player.equals("B")||player.equals("Q"))) {
                if (isSongFinished.get()){
                    isSongFinished.set(false);
                    System.out.println("Song finished ");
                    isPlaying = true;
                    break;
                }

                System.out.print("Enter your choice: ");

                if(sc.hasNext()){
                    player = sc.next().toUpperCase();
                }
                switch (player) {
                    case "P" -> {
                        clip.start();
                        isPlaying = true;
                    }
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "S" -> clip.stop();
                    case "N" -> {
                        if(i== files.size()-1){
                            i=0;
                            clip.close();
                            System.out.println("your looping through same songs again");

                        }else{
                        clip.close();
                        }
                    }
                    case "B" -> {
                        clip.close();
                        if(i==0){
                        i--;
                        }else {
                            i-=2;
                        }
                    }
                    case "Q" -> {
                        i = files.size();
                        clip.close();
                        System.out.println("_____Thanks for playing___!");
                    }
                    default -> System.out.println("invalid choice");
                }



            }
            player ="";

        }catch (IllegalStateException r) {
            System.out.println("idk");
        } catch (LineUnavailableException e) {
            System.out.println("Unable to play clip");
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Audio format not supported");
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        } catch (IOException e) {
            System.out.println("something went wrong");
        } finally {

        }

    }
    sc.close();
}