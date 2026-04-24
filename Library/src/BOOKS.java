import java.util.Scanner;
public class BOOKS {
    void section(){
        String[][] sectionHis = {{"H11","H12","H13","H14","H15","H16","H17","H18","H19","H110"},{"H21","H22","H23","H24","H25","H26","H27","H28","H29","H210"},{"H31","H32","H33","H34","H35","H36","H37","H38","H39","H310"},{"H41","H42","H43","H44","H45","H46","H47","H48","H49","H410"},{"H51","H52","H53","H54","H55","H56","H57","H58","H59","H510"}};
        String[][] sectionGeo = {{"G11","G12","G13","G14","G15","G16","G17","G18","G19","G110"},{"G21","G22","G23","G24","G25","G26","G27","G28","G29","G210"},{"G31","G32","G33","G34","G35","G36","G37","G38","G39","G310"},{"G41","G42","G43","G44","G45","G46","G47","G48","G49","G410"},{"G51","G52","G53","G54","G55","G56","G57","G58","G59","G510"}};
        String[][] sectionMat = {{"M11","M12","M13","M14","M15","M16","M17","M18","M19","M110"},{"M21","M22","M23","M24","M25","M26","M27","M28","M29","M210"},{"M31","M32","M33","M34","M35","M36","M37","M38","M39","M310"},{"M41","M42","M43","M44","M45","M46","M47","M48","M49","M410"},{"M51","M52","M53","M54","M55","M56","M57","M58","M59","M510"}};
        String[][] sectionPgrg = {{"P11","P12","P13","P14","P15","P16","P17","P18","P19","P110"},{"P21","P22","P23","P24","P25","P26","P27","P28","P29","P210"},{"P31","P32","P33","P34","P35","P36","P37","P38","P39","P310"},{"P41","P42","P43","P44","P45","P46","P47","P48","P49","P410"},{"P51","P52","P53","P54","P55","P56","P57","P58","P59","P510"}};
        String[][] sectionDaStr = {{"DST11","DST12","DST13","DST14","DST15","DST16","DST17","DST18","DST19","DST110"},{"DST21","DST22","DST23","DST24","DST25","DST26","DST27","DST28","DST29","DST210"},{"DST31","DST32","DST33","DST34","DST35","DST36","DST37","DST38","DST39","DST310"},{"DST41","DST42","DST43","DST44","DST45","DST46","DST47","DST48","DST49","DST410"},{"DST51","DST52","DST53","DST54","DST55","DST56","DST57","DST58","DST59","DST510"}};
        String[][] sectionRob = {{"R11","R12","R13","R14","R15","R16","R17","R18","R19","R110"}, {"R21","R22","R23","R24","R25","R26","R27","R28","R29","R210"}, {"R31","R32","R33","R34","R35","R36","R37","R38","R39","R310"}, {"R41","R42","R43","R44","R45","R46","R47","R48","R49","R410"}, {"R51","R52","R53","R54","R55","R56","R57","R58","R59","R510"}};
        String[][] sectionEC = {{"E11","E12","E13","E14","E15","E16","E17","E18","E19","E110"}, {"E21","E22","E23","E24","E25","E26","E27","E28","E29","E210"},{"E31","E32","E33","E34","E35","E36","E37","E38","E39","E310"},{"E41","E42","E43","E44","E45","E46","E47","E48","E49","E410"},{"E51","E52","E53","E54","E55","E56","E57","E58","E59","E510"}};
        String[][] sectionCv = {{"C11","C12","C13","C14","C15","C16","C17","C18","C19","C110"}, {"C21","C22","C23","C24","C25","C26","C27","C28","C29","C210"}, {"C31","C32","C33","C34","C35","C36","C37","C38","C39","C310"}, {"C41","C42","C43","C44","C45","C46","C47","C48","C49","C410"}, {"C51","C52","C53","C54","C55","C56","C57","C58","C59","C510"}};
        String[][] sectionMech = {{"MCH11","MCH12","MCH13","MCH14","MCH15","MCH16","MCH17","MCH18","MCH19","MCH110"}, {"MCH21","MCH22","MCH23","MCH24","MCH25","MCH26","MCH27","MCH28","MCH29","MCH210"}, {"MCH31","MCH32","MCH33","MCH34","MCH35","MCH36","MCH37","MCH38","MCH39","MCH310"}, {"MCH41","MCH42","MCH43","MCH44","MCH45","MCH46","MCH47","MCH48","MCH49","MCH410"}, {"MCH51","MCH52","MCH53","MCH54","MCH55","MCH56","MCH57","MCH58","MCH59","MCH510"}};
        String[][] sectionChe= {{"CH11","CH12","CH13","CH14","CH15","CH16","CH17","CH18","CH19","CH110"}, {"CH21","CH22","CH23","CH24","CH25","CH26","CH27","CH28","CH29","CH210"}, {"CH31","CH32","CH33","CH34","CH35","CH36","CH37","CH38","CH39","CH310"}, {"CH41","CH42","CH43","CH44","CH45","CH46","CH47","CH48","CH49","CH410"}, {"CH51","CH52","CH53","CH54","CH55","CH56","CH57","CH58","CH59","CH510"}};
        String[][] sectionKanltr = {{"KL11","KL12","KL13","KL14","KL15","KL16","KL17","KL18","KL19","KL110"}, {"KL21","KL22","KL23","KL24","KL25","KL26","KL27","KL28","KL29","KL210"}, {"KL31","KL32","KL33","KL34","KL35","KL36","KL37","KL38","KL39","KL310"}, {"KL41","KL42","KL43","KL44","KL45","KL46","KL47","KL48","KL49","KL410"}, {"KL51","KL52","KL53","KL54","KL55","KL56","KL57","KL58","KL59","KL510"}};
        String[][] sectionEngltr = {{"EL11","EL12","EL13","EL14","EL15","EL16","EL17","EL18","EL19","EL110"}, {"EL21","EL22","EL23","EL24","EL25","EL26","EL27","EL28","EL29","EL210"}, {"EL31","EL32","EL33","EL34","EL35","EL36","EL37","EL38","EL39","EL310"}, {"EL41","EL42","EL43","EL44","EL45","EL46","EL47","EL48","EL49","EL410"}, {"EL51","EL52","EL53","EL54","EL55","EL56","EL57","EL58","EL59","EL510"}};
        String[][] sectionHinltr = {{"HL11","HL12","HL13","HL14","HL15","HL16","HL17","HL18","HL19","HL110"}, {"HL21","HL22","HL23","HL24","HL25","HL26","HL27","HL28","HL29","HL210"}, {"HL31","HL32","HL33","HL34","HL35","HL36","HL37","HL38","HL39","HL310"}, {"HL41","HL42","HL43","HL44","HL45","HL46","HL47","HL48","HL49","HL410"}, {"HL51","HL52","HL53","HL54","HL55","HL56","HL57","HL58","HL59","HL510"}};
        String[][] sectionJapManga = {{"JM11","JM12","JM13","JM14","JM15","JM16","JM17","JM18","JM19","JM110"}, {"JM21","JM22","JM23","JM24","JM25","JM26","JM27","JM28","JM29","JM210"}, {"JM31","JM32","JM33","JM34","JM35","JM36","JM37","JM38","JM39","JM310"}, {"JM41","JM42","JM43","JM44","JM45","JM46","JM47","JM48","JM49","JM410"}, {"JM51","JM52","JM53","JM54","JM55","JM56","JM57","JM58","JM59","JM510"}};
        String[][] sectionFrgLtr = {{"FL11","FL12","FL13","FL14","FL15","FL16","FL17","FL18","FL19","FL110"}, {"FL21","FL22","FL23","FL24","FL25","FL26","FL27","FL28","FL29","FL210"}, {"FL31","FL32","FL33","FL34","FL35","FL36","FL37","FL38","FL39","FL310"}, {"FL41","FL42","FL43","FL44","FL45","FL46","FL47","FL48","FL49","FL410"}, {"FL51","FL52","FL53","FL54","FL55","FL56","FL57","FL58","FL59","FL510"}};
        Scanner sc = new Scanner(System.in);
        System.out.println("______________________________");
        int sec;
           System.out.println("""
                1.sectionHis       2.sectionGeo
                3.sectionMat       4.sectionPgrg
                5.sectionDaStr     6.sectionRob
                7.sectionEC        8.sectionCv
                9.sectionMech      10.sectionChe
                11.sectionKanltr   12.sectionEngltr
                13.sectionHinltr   14.sectionJapManga
                15.sectionFrgLtr
                """);

        System.out.println("______________________________");

        System.out.print("Enter the section number ");
        sec=sc.nextInt();
        switch (sec) {
            case 1 -> {
                for (int i = 0; i < sectionHis.length; i++) {
                    for (String his : sectionHis[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 2 -> {
                for (int i = 0; i < sectionGeo.length; i++) {
                    for (String his : sectionGeo[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 3 -> {
                for (int i = 0; i < sectionMat.length; i++) {
                    for (String his : sectionMat[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 4 -> {
                for (int i = 0; i < sectionPgrg.length; i++) {
                    for (String his : sectionPgrg[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 5 -> {
                for (int i = 0; i < sectionDaStr.length; i++) {
                    for (String his : sectionDaStr[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 6 -> {
                for (int i = 0; i < sectionRob.length; i++) {
                    for (String his : sectionRob[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 7 -> {
                for (int i = 0; i < sectionEC.length; i++) {
                    for (String his : sectionEC[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 8 -> {
                for (int i = 0; i < sectionCv.length; i++) {
                    for (String his : sectionCv[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 9 -> {
                for (int i = 0; i < sectionMech.length; i++) {
                    for (String his : sectionMech[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 10 -> {
                for (int i = 0; i < sectionChe.length; i++) {
                    for (String his : sectionChe[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 11 -> {
                for (int i = 0; i < sectionKanltr.length; i++) {
                    for (String his : sectionKanltr[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 12 -> {
                for (int i = 0; i < sectionEngltr.length; i++) {
                    for (String his : sectionEngltr[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 13 -> {
                for (int i = 0; i < sectionHinltr.length; i++) {
                    for (String his : sectionHinltr[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 14 -> {
                for (int i = 0; i < sectionJapManga.length; i++) {
                    for (String his : sectionJapManga[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            case 15 -> {
                for (int i = 0; i < sectionFrgLtr.length; i++) {
                    for (String his : sectionFrgLtr[i]) {
                        System.out.print(his + " ");
                    }
                    System.out.println();
                }
            }
            default -> {
                System.out.println("Enter a valid key(1-15)");
            }

        }
           System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
           System.out.println("____Thank__🙏🏻__you____");
           System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
    }

}
