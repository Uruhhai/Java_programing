package lab9.task2;

import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumerMain {

    private static final int BUFFER_CAPACITY = 10;
    private static final int PRODUCERS_COUNT = 5;
    private static final int TRANSLATORS_COUNT = 2;
    private static final int MESSAGES_TO_CONSUME = 100;

    public static void main(String[] args) throws InterruptedException {
        RingBuffer<String> rawBuffer = new RingBuffer<>(BUFFER_CAPACITY);
        RingBuffer<String> translatedBuffer = new RingBuffer<>(BUFFER_CAPACITY);
        AtomicInteger messageCounter = new AtomicInteger(1);

        // 1) 5 потоків-демонів генерують рядки у перший кільцевий буфер
        for (int i = 1; i <= PRODUCERS_COUNT; i++) {
            final int producerId = i;
            Thread producer = new Thread(() -> {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        int msgNum = messageCounter.getAndIncrement();
                        String msg = "Потік № " + producerId + " згенерував повідомлення " + msgNum;
                        rawBuffer.put(msg);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Producer-" + producerId);
            producer.setDaemon(true);
            producer.start();
        }

        // 2) 2 потоки-демони перекладають рядки з першого буфера у другий
        for (int i = 1; i <= TRANSLATORS_COUNT; i++) {
            final int translatorId = i;
            Thread translator = new Thread(() -> {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        String rawMessage = rawBuffer.take();
                        String translatedMessage = "Потік № " + translatorId
                                + " переклав повідомлення [" + rawMessage + "]";
                        translatedBuffer.put(translatedMessage);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Translator-" + translatorId);
            translator.setDaemon(true);
            translator.start();
        }

        // 3) Основний потік вичитує та роздруковує 100 повідомлень із другого буфера
        for (int i = 1; i <= MESSAGES_TO_CONSUME; i++) {
            String finalMessage = translatedBuffer.take();
            System.out.println(i + ". " + finalMessage);
        }

        System.out.println("Успішно прочитано " + MESSAGES_TO_CONSUME
                + " повідомлень. Основний потік завершується (демони зупиняться автоматично).");
    }
}