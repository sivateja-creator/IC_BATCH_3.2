import java.util.*;

public class OnlineExaminationManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> questions = new ArrayList<>();
        ArrayList<String> answers = new ArrayList<>();

        HashMap<Integer, Integer> scores = new HashMap<>();

        HashSet<Integer> registeredStudents = new HashSet<>();

        Queue<Integer> waitingList = new LinkedList<>();

        TreeMap<Integer, Integer> rankings = new TreeMap<>();

        int choice;

        do {
            System.out.println("\n===== ONLINE EXAMINATION MANAGEMENT =====");
            System.out.println("1. Add Examination Question");
            System.out.println("2. Display Questions");
            System.out.println("3. Register Student");
            System.out.println("4. Add Student to Waiting List");
            System.out.println("5. Conduct Examination");
            System.out.println("6. Display Examination Results");
            System.out.println("7. Display All Registered Students");
            System.out.println("8. Display Student Rankings");
            System.out.println("9. Display Waiting List");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Question: ");
                    String question = sc.nextLine().trim();

                    if (question.isEmpty()) {
                        System.out.println("Question Cannot Be Empty!");
                        break;
                    }

                    System.out.print("Enter Correct Answer: ");
                    String answer = sc.nextLine().trim();

                    if (answer.isEmpty()) {
                        System.out.println("Answer Cannot Be Empty!");
                    } else {
                        questions.add(question);
                        answers.add(answer);
                        System.out.println("Question Added Successfully!");
                    }
                    break;

                case 2:
                    if (questions.isEmpty()) {
                        System.out.println("No Questions Available!");
                    } else {
                        System.out.println("\n===== EXAMINATION QUESTIONS =====");

                        for (int i = 0; i < questions.size(); i++) {
                            System.out.println((i + 1) + ". " + questions.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (registeredStudents.add(id)) {
                        System.out.println("Student Registered Successfully!");
                    } else {
                        System.out.println("Student Already Registered!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int queueId = sc.nextInt();

                    if (!registeredStudents.contains(queueId)) {
                        System.out.println("Student Not Registered!");
                    } else if (scores.containsKey(queueId)) {
                        System.out.println("Student Already Completed Examination!");
                    } else if (waitingList.contains(queueId)) {
                        System.out.println("Student Already in Waiting List!");
                    } else {
                        waitingList.offer(queueId);
                        System.out.println("Student Added to Waiting List!");
                    }
                    break;

                case 5:
                    if (waitingList.isEmpty()) {
                        System.out.println("No Students Waiting for Examination!");
                        break;
                    }

                    if (questions.isEmpty()) {
                        System.out.println("Please Add Examination Questions First!");
                        break;
                    }

                    int studentId = waitingList.poll();

                    int score = 0;

                    System.out.println("\n===== EXAMINATION STARTED =====");
                    System.out.println("Student ID: " + studentId);

                    for (int i = 0; i < questions.size(); i++) {

                        System.out.println("\nQuestion " + (i + 1) + ": " + questions.get(i));

                        System.out.print("Your Answer: ");
                        String studentAnswer = sc.nextLine().trim();

                        if (studentAnswer.equalsIgnoreCase(answers.get(i))) {
                            score++;
                        }
                    }

                    scores.put(studentId, score);

                    System.out.println("\nExamination Completed!");
                    System.out.println("Student ID: " + studentId);
                    System.out.println("Score: " + score + "/" + questions.size());
                    break;

                case 6:
                    if (scores.isEmpty()) {
                        System.out.println("No Examination Results Available!");
                    } else {
                        System.out.println("\n===== EXAMINATION RESULTS =====");

                        for (Map.Entry<Integer, Integer> entry : scores.entrySet()) {
                            System.out.println("Student ID: " + entry.getKey()
                                    + " | Score: " + entry.getValue()
                                    + "/" + questions.size());
                        }
                    }
                    break;

                case 7:
                    if (registeredStudents.isEmpty()) {
                        System.out.println("No Registered Students!");
                    } else {
                        System.out.println("\n===== ALL REGISTERED STUDENTS =====");

                        for (int student : registeredStudents) {
                            if (scores.containsKey(student)) {
                                System.out.println("Student ID: " + student
                                        + " | Score: " + scores.get(student));
                            } else {
                                System.out.println("Student ID: " + student
                                        + " | Examination Pending");
                            }
                        }

                        System.out.println("Total Registered Students: "
                                + registeredStudents.size());
                    }
                    break;

                case 8:
                    if (scores.isEmpty()) {
                        System.out.println("No Rankings Available!");
                    } else {
                        rankings.clear();

                        ArrayList<Map.Entry<Integer, Integer>> resultList = new ArrayList<>(scores.entrySet());

                        resultList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

                        int rank = 1;

                        System.out.println("\n===== STUDENT RANKINGS =====");

                        for (Map.Entry<Integer, Integer> entry : resultList) {
                            rankings.put(entry.getKey(), rank);

                            System.out.println("Student ID: " + entry.getKey()
                                    + " | Score: " + entry.getValue()
                                    + " | Rank: " + rank);

                            rank++;
                        }
                    }
                    break;

                case 9:
                    if (waitingList.isEmpty()) {
                        System.out.println("Waiting List is Empty!");
                    } else {
                        System.out.println("\n===== EXAMINATION WAITING LIST =====");

                        for (int student : waitingList) {
                            System.out.println("Student ID: " + student);
                        }
                    }
                    break;

                case 10:
                    System.out.println("Examination Management System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}