package javax.microedition.media;

import emulator.Emulator;
import emulator.custom.Recovered_0b90e73295e6;
import emulator.media.amr.Recovered_10c36f5c33ea;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.media.control.MIDIControlImpl;
import javax.microedition.media.control.ToneControlImpl;
import javax.microedition.media.control.VolumeControlImpl;
import javax.sound.midi.MetaEventListener;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequence;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.AudioFormat.Encoding;
import javax.sound.sampled.DataLine.Info;
import javax.sound.sampled.LineEvent.Type;

public class PlayerImpl implements Player, Runnable, LineListener, MetaEventListener {
   Object __f_a_7fd512f142a6;
   Thread __f_a_cba35d81efca;
   Sequencer __f_a_2e70e7e8eebd;
   Synthesizer __f_a_01f58038b79f;
   MidiChannel[] __f_a_f61a2a6a8187;
   boolean __f_a_bbeebd879e1d;
   boolean __f_b_bbeebd879e1d;
   private int __f_a_a83dd0ccbffe;
   private String __f_a_388008bbb2ba;
   private Vector __f_a_9710203407b8;
   Control __f_a_29b4b7c27ac4;
   Control __f_b_29b4b7c27ac4;
   Control __f_c_29b4b7c27ac4;
   Control[] __f_a_39229868e0ea;
   TimeBase __f_a_7f930a7a9096;
   public int loopCount;
   public int dataLen;
   static Class __f_a_aff7202b29a5;

   public PlayerImpl(InputStream var1, String var2) throws IOException {
      this.__f_a_388008bbb2ba = var2;
      this.loopCount = 1;
      this.dataLen = var1.available();
      if (var2.equalsIgnoreCase("audio/amr")) {
         this.__m_a_dbfd59a4e611(var1);
      } else if (var2.equalsIgnoreCase("audio/x-wav") || var2.equalsIgnoreCase("audio/wav")) {
         this.__m_b_dbfd59a4e611(var1);
      } else if (!var2.equalsIgnoreCase("audio/x-midi") && !var2.equalsIgnoreCase("audio/midi")) {
         try {
            this.__m_c_dbfd59a4e611(var1);
         } catch (Exception var8) {
            try {
               this.__m_b_dbfd59a4e611(var1);
            } catch (Exception var7) {
               try {
                  this.__m_a_dbfd59a4e611(var1);
               } catch (Exception var6) {
                  Emulator.getEmulator().getLogStream().println("*** unsupported sound format ***");
                  this.__f_a_7fd512f142a6 = null;
               }
            }
         }
      } else {
         this.__m_c_dbfd59a4e611(var1);
      }

      this.__f_a_a83dd0ccbffe = 100;
      this.setLevel(100);
      this.__f_a_9710203407b8 = new Vector();
      this.__f_a_7f930a7a9096 = Manager.getSystemTimeBase();
   }

   private void __m_a_dbfd59a4e611(InputStream var1) throws IOException {
      try {
         byte[] var2;
         if ((var2 = Recovered_10c36f5c33ea.__m_a_011c311a0b33(Recovered_0b90e73295e6.__m_a_26473517d71c(var1))) == null) {
            throw new MediaException("Cannot parse AMR data");
         }

         AudioFormat var3 = new AudioFormat(Encoding.PCM_SIGNED, 8000.0F, 16, 1, 2, 8000.0F, false);
         AudioInputStream var4 = new AudioInputStream(new ByteArrayInputStream(var2), var3, -1L);
         Clip var6;
         (var6 = (Clip)AudioSystem.getLine(
               new Info(__f_a_aff7202b29a5 == null ? (__f_a_aff7202b29a5 = class$("javax.sound.sampled.Clip")) : __f_a_aff7202b29a5, var3)
            ))
            .addLineListener(this);
         var6.open(var4);
         this.__f_a_7fd512f142a6 = var6;
      } catch (Exception var7) {
         this.__f_a_7fd512f142a6 = null;
         throw new IOException("AMR realize error!");
      }

      this.__f_b_29b4b7c27ac4 = new ToneControlImpl();
      this.__f_c_29b4b7c27ac4 = new VolumeControlImpl(this);
      this.__f_a_39229868e0ea = new Control[]{this.__f_b_29b4b7c27ac4, this.__f_c_29b4b7c27ac4};
   }

   private void __m_b_dbfd59a4e611(InputStream var1) throws IOException {
      try {
         this.__f_a_7fd512f142a6 = AudioSystem.getAudioInputStream(var1);
      } catch (Exception var6) {
         this.__f_a_7fd512f142a6 = null;
         throw new IOException("WAV realize error!");
      }

      try {
         AudioInputStream var2;
         AudioFormat var3;
         if ((var3 = (var2 = (AudioInputStream)this.__f_a_7fd512f142a6).getFormat()).getEncoding() == Encoding.ULAW || var3.getEncoding() == Encoding.ALAW) {
            AudioFormat var4;
            var2 = AudioSystem.getAudioInputStream(
               var4 = new AudioFormat(
                  Encoding.PCM_SIGNED,
                  var3.getSampleRate(),
                  var3.getSampleSizeInBits() * 2,
                  var3.getChannels(),
                  var3.getFrameSize() * 2,
                  var3.getFrameRate(),
                  true
               ),
               var2
            );
            var3 = var4;
         }

         Clip var5;
         (var5 = (Clip)AudioSystem.getLine(
               new Info(
                  __f_a_aff7202b29a5 == null ? (__f_a_aff7202b29a5 = class$("javax.sound.sampled.Clip")) : __f_a_aff7202b29a5,
                  var2.getFormat(),
                  (int)var2.getFrameLength() * var3.getFrameSize()
               )
            ))
            .addLineListener(this);
         var5.open(var2);
         this.__f_a_7fd512f142a6 = var5;
      } catch (Exception var7) {
         this.__f_a_7fd512f142a6 = null;
         throw new IOException();
      }

      this.__f_b_29b4b7c27ac4 = new ToneControlImpl();
      this.__f_c_29b4b7c27ac4 = new VolumeControlImpl(this);
      this.__f_a_39229868e0ea = new Control[]{this.__f_b_29b4b7c27ac4, this.__f_c_29b4b7c27ac4};
   }

   private void __m_c_dbfd59a4e611(InputStream var1) throws IOException {
      try {
         this.__f_a_7fd512f142a6 = MidiSystem.getSequence(var1);
      } catch (Exception var3) {
         this.__f_a_7fd512f142a6 = null;
      }

      try {
         this.__f_a_2e70e7e8eebd = MidiSystem.getSequencer();
         if (this.__f_a_2e70e7e8eebd instanceof Synthesizer) {
            this.__f_a_01f58038b79f = (Synthesizer)this.__f_a_2e70e7e8eebd;
            this.__f_a_f61a2a6a8187 = this.__f_a_01f58038b79f.getChannels();
         }
      } catch (Exception var5) {
         this.__f_a_7fd512f142a6 = null;
         throw new IOException();
      }

      this.__f_a_2e70e7e8eebd.addMetaEventListener(this);

      try {
         this.__f_a_2e70e7e8eebd.open();
         if (this.__f_a_7fd512f142a6 != null) {
            this.__f_a_2e70e7e8eebd.setSequence((Sequence)this.__f_a_7fd512f142a6);
         }
      } catch (Exception var4) {
         this.__f_a_7fd512f142a6 = null;
         throw new IOException();
      }

      this.__f_a_29b4b7c27ac4 = new MIDIControlImpl();
      this.__f_b_29b4b7c27ac4 = new ToneControlImpl();
      this.__f_c_29b4b7c27ac4 = new VolumeControlImpl(this);
      this.__f_a_39229868e0ea = new Control[]{this.__f_b_29b4b7c27ac4, this.__f_c_29b4b7c27ac4, this.__f_a_29b4b7c27ac4};
   }

   public void addPlayerListener(PlayerListener var1) throws IllegalStateException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else {
         if (var1 != null) {
            this.__f_a_9710203407b8.add(var1);
         }
      }
   }

   public void removePlayerListener(PlayerListener var1) throws IllegalStateException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else {
         if (var1 != null) {
            this.__f_a_9710203407b8.remove(var1);
         }
      }
   }

   protected void notifyListeners(String var1, Object var2) {
      Enumeration var4 = this.__f_a_9710203407b8.elements();

      while(var4.hasMoreElements()) {
         ((PlayerListener)var4.nextElement()).playerUpdate(this, var1, var2);
      }
   }

   public void close() {
      if (this.__f_a_cba35d81efca != null) {
         try {
            this.stop();
         } catch (Exception var2) {
         }
      }

      if (this.__f_a_7fd512f142a6 instanceof Sequence) {
         this.__f_a_2e70e7e8eebd.close();
      }

      this.__f_a_7fd512f142a6 = null;
      this.__f_a_a83dd0ccbffe = 0;
      this.notifyListeners("closed", null);
   }

   public void deallocate() throws IllegalStateException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else if (this.__f_a_a83dd0ccbffe == 400) {
         try {
            this.stop();
         } catch (MediaException var2) {
         }
      } else {
         PlayerImpl var10000;
         short var10001;
         if (this.__f_a_a83dd0ccbffe == 300) {
            var10000 = this;
            var10001 = 200;
         } else {
            if (this.__f_a_a83dd0ccbffe != 200) {
               return;
            }

            var10000 = this;
            var10001 = 100;
         }

         var10000.__f_a_a83dd0ccbffe = var10001;
      }
   }

   public String getContentType() {
      return this.__f_a_388008bbb2ba;
   }

   public long getDuration() {
      double var1 = 0.0;
      double var10000;
      if (this.__f_a_7fd512f142a6 instanceof Sequence) {
         var10000 = (double)((Sequence)this.__f_a_7fd512f142a6).getMicrosecondLength() / 1000000.0;
      } else {
         if (!(this.__f_a_7fd512f142a6 instanceof Clip)) {
            return (long)(var1 * 1000000.0);
         }

         Clip var3;
         var10000 = (double)(
            (float)(var3 = (Clip)this.__f_a_7fd512f142a6).getBufferSize() / ((float)var3.getFormat().getFrameSize() * var3.getFormat().getFrameRate())
         );
      }

      var1 = var10000;
      return (long)(var1 * 1000000.0);
   }

   public long getMediaTime() {
      if (this.__f_a_7fd512f142a6 instanceof Clip) {
         return (long)((Clip)this.__f_a_7fd512f142a6).getFramePosition();
      } else {
         return this.__f_a_7fd512f142a6 instanceof Sequence ? this.__f_a_2e70e7e8eebd.getMicrosecondPosition() / 1000L : 0L;
      }
   }

   public long setMediaTime(long var1) {
      long var3 = 0L;
      if (this.__f_a_7fd512f142a6 instanceof Clip) {
         var3 = (long)((Clip)this.__f_a_7fd512f142a6).getFramePosition();
         if (var1 < var3) {
            var3 = var1;
         }

         ((Clip)this.__f_a_7fd512f142a6).setFramePosition((int)var1);
      } else if (this.__f_a_7fd512f142a6 instanceof Sequence) {
         var3 = ((Sequence)this.__f_a_7fd512f142a6).getMicrosecondLength();
         if (var1 * 1000L < var3) {
            var3 = var1 * 1000L;
         }

         this.__f_a_2e70e7e8eebd.setMicrosecondPosition(var3);
      }

      return var3;
   }

   public int getState() {
      return this.__f_a_a83dd0ccbffe;
   }

   public void prefetch() throws IllegalStateException, MediaException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else {
         if (this.__f_a_a83dd0ccbffe == 100) {
            this.realize();
         } else if (this.__f_a_a83dd0ccbffe != 200) {
            return;
         }

         this.__f_a_a83dd0ccbffe = 300;
      }
   }

   public void realize() throws IllegalStateException, MediaException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else {
         if (this.__f_a_a83dd0ccbffe == 100) {
            this.__f_a_a83dd0ccbffe = 200;
         }
      }
   }

   public void setLoopCount(int var1) {
      if (var1 == 0) {
         throw new IllegalArgumentException();
      } else {
         this.loopCount = var1;
      }
   }

   public void start() throws IllegalStateException, MediaException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else {
         if (this.__f_a_a83dd0ccbffe != 400) {
            this.__f_a_cba35d81efca = new Thread(this);
            this.__f_a_cba35d81efca.start();
            this.__f_a_a83dd0ccbffe = 400;
            this.notifyListeners("started", new Long(0L));
         }
      }
   }

   public void stop() throws IllegalStateException, MediaException {
      if (this.__f_a_a83dd0ccbffe == 0) {
         throw new IllegalStateException();
      } else {
         if (this.__f_a_cba35d81efca != null) {
            Thread var1 = this.__f_a_cba35d81efca;
            this.__f_a_cba35d81efca = null;

            while(var1.isAlive()) {
            }
         }
      }
   }

   public Control getControl(String var1) {
      if (var1.indexOf("VolumeControl") != -1) {
         return this.__f_c_29b4b7c27ac4;
      } else if (var1.indexOf("ToneControl") != -1) {
         return this.__f_b_29b4b7c27ac4;
      } else {
         return var1.indexOf("MIDIControl") != -1 ? this.__f_a_29b4b7c27ac4 : null;
      }
   }

   public Control[] getControls() {
      return this.__f_a_39229868e0ea;
   }

   public void run() {
      int var1 = this.loopCount;

      do {
         this.__f_a_bbeebd879e1d = this.__f_b_bbeebd879e1d = false;
         if (this.__f_a_7fd512f142a6 instanceof Sequence && this.__f_a_cba35d81efca != null) {
            this.__f_a_2e70e7e8eebd.start();

            while(!this.__f_a_bbeebd879e1d && this.__f_a_cba35d81efca != null) {
               try {
                  Thread.sleep(99L);
               } catch (Exception var4) {
                  break;
               }
            }

            this.__f_a_2e70e7e8eebd.stop();
         } else if (this.__f_a_7fd512f142a6 instanceof Clip && this.__f_a_cba35d81efca != null) {
            Clip var2;
            (var2 = (Clip)this.__f_a_7fd512f142a6).start();

            while(!this.__f_b_bbeebd879e1d && this.__f_a_cba35d81efca != null) {
               try {
                  Thread.sleep(99L);
               } catch (Exception var5) {
                  break;
               }
            }

            var2.stop();
         }

         this.setMediaTime(0L);
         if (var1 > 0) {
            --var1;
         }
      } while(this.__f_a_cba35d81efca != null && var1 != 0);

      this.__f_a_cba35d81efca = null;
      this.__f_a_a83dd0ccbffe = 300;
      PlayerImpl var10000;
      String var10001;
      Long var10002;
      if (!this.__f_b_bbeebd879e1d && !this.__f_a_bbeebd879e1d) {
         var10000 = this;
         var10001 = "stopped";
         var10002 = new Long(0L);
      } else {
         var10000 = this;
         var10001 = "endOfMedia";
         var10002 = new Long(0L);
      }

      var10000.notifyListeners(var10001, var10002);
      if (this.__f_a_7fd512f142a6 instanceof Sequence) {
         this.__f_a_2e70e7e8eebd.close();
      }
   }

   public void update(LineEvent var1) {
      if (var1.getType() == Type.STOP) {
         this.__f_b_bbeebd879e1d = true;
      }
   }

   public void meta(MetaMessage var1) {
      if (var1.getType() == 47) {
         this.__f_a_bbeebd879e1d = true;
      }
   }

   public void setLevel(int var1) {
      double var2 = (double)var1 / 100.0;
      if (this.__f_a_7fd512f142a6 instanceof Clip) {
         try {
            Clip var9;
            FloatControl var5 = (FloatControl)(var9 = (Clip)this.__f_a_7fd512f142a6).getControl(javax.sound.sampled.FloatControl.Type.MASTER_GAIN);
            float var6 = (float)(Math.log(var2 == 0.0 ? 1.0E-4 : var2) / Math.log(10.0) * 20.0);
            var5.setValue(var6);
         } catch (Exception var7) {
         }
      } else {
         if (this.__f_a_7fd512f142a6 instanceof Sequence) {
            try {
               for(int var4 = 0; var4 < this.__f_a_f61a2a6a8187.length; ++var4) {
                  this.__f_a_f61a2a6a8187[var4].controlChange(7, (int)(var2 * 127.0));
               }

               return;
            } catch (Exception var8) {
            }
         }
      }
   }

   public TimeBase getTimeBase() {
      if (this.__f_a_a83dd0ccbffe != 100 && this.__f_a_a83dd0ccbffe != 0) {
         return this.__f_a_7f930a7a9096;
      } else {
         throw new IllegalStateException();
      }
   }

   public void setTimeBase(TimeBase var1) throws MediaException {
      if (this.__f_a_a83dd0ccbffe != 100 && this.__f_a_a83dd0ccbffe != 400 && this.__f_a_a83dd0ccbffe != 0) {
         throw new MediaException("TimeBase can't be set on this player.");
      } else {
         throw new IllegalStateException();
      }
   }

   static Class class$(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var2) {
         throw new NoClassDefFoundError(var2.getMessage());
      }
   }
}
