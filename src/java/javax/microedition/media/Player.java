package javax.microedition.media;

public interface Player extends Controllable {
   int CLOSED = 0;
   int UNREALIZED = 100;
   int REALIZED = 200;
   int PREFETCHED = 300;
   int STARTED = 400;
   long TIME_UNKNOWN = -1L;

   void addPlayerListener(PlayerListener var1) throws IllegalStateException;

   void close();

   void deallocate() throws IllegalStateException;

   String getContentType();

   long getDuration();

   long getMediaTime();

   int getState();

   void prefetch() throws IllegalStateException, MediaException;

   void realize() throws IllegalStateException, MediaException;

   void removePlayerListener(PlayerListener var1) throws IllegalStateException;

   void setLoopCount(int var1);

   long setMediaTime(long var1);

   void start() throws IllegalStateException, MediaException;

   void stop() throws IllegalStateException, MediaException;

   void setTimeBase(TimeBase var1) throws MediaException;

   TimeBase getTimeBase();
}
