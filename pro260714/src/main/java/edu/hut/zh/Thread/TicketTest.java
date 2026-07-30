package edu.hut.zh.Thread;

public class TicketTest {
    public static void main(String[] args) {

        Ticket ticket = new Ticket();
        Thread t1 = new Thread(ticket, "窗口A");
        Thread t2 = new Thread(ticket, "窗口B");
        Thread t3 = new Thread(ticket, "窗口C");
        Thread t4 = new Thread(ticket, "窗口D");
        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }
}
