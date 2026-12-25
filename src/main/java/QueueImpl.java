import org.apache.log4j.Logger;

public class QueueImpl<E> implements Queue<E>{
    final static Logger logger = Logger.getLogger(QueueImpl.class);

    private E[] data;
    private int p;

    public QueueImpl(int len) {
        this.data = (E[])new Object[len];
        logger.info("nova cua de " + len+" elements");

    }

    public void push(E e) throws FullQueueException {
        logger.info("pre: 'push' nou element "+ e);
        if (isFull()) {
            logger.error("Cua plena");
            throw new FullQueueException();
        }

        this.data[this.p++]=e;
        logger.info("post: nou element "+ e);

    }


    public E pop() throws EmptyQueueException {
        if (isEmpty()) {
            logger.error("Cua buida");
            throw new EmptyQueueException();
        }

        E first = data[0];
        System.arraycopy(data, 1, data, 0, p - 1);
        p--;
        data[p] = null;
        logger.info("Element extret: " + first);
        return first;
    }

    private boolean isFull() {
        return p == data.length;
    }

    private boolean isEmpty() {
        return p == 0;
    }

    public int size() {
        return this.p;
    }
}
