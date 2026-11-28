package org.example.codecaudit;

import android.app.Activity;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.Arrays;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        StringBuilder report = new StringBuilder("Android API ").append(Build.VERSION.SDK_INT).append('\n');
        for (MediaCodecInfo codec : new MediaCodecList(MediaCodecList.REGULAR_CODECS).getCodecInfos()) {
            if (Build.VERSION.SDK_INT >= 29 && codec.isAlias()) continue;
            for (String type : codec.getSupportedTypes()) {
                if (!type.startsWith("video/")) continue;
                report.append('\n').append(codec.getName()).append(codec.isEncoder() ? " encode " : " decode ").append(type);
                if (Build.VERSION.SDK_INT >= 29) report.append(" hardware=").append(codec.isHardwareAccelerated());
                try {
                    MediaCodecInfo.CodecCapabilities caps = codec.getCapabilitiesForType(type);
                    MediaCodecInfo.VideoCapabilities video = caps.getVideoCapabilities();
                    report.append("\nformats=").append(Arrays.toString(caps.colorFormats));
                    report.append("\nprofile/level (Android constants):");
                    for (MediaCodecInfo.CodecProfileLevel p : caps.profileLevels) {
                        report.append(' ').append(p.profile).append('/').append(p.level);
                    }
                    report.append("\nbits/s=").append(video.getBitrateRange());
                    report.append(" instance limit=").append(caps.getMaxSupportedInstances());
                    int[][] sizes = {{1280,720}, {1920,1080}, {3840,2160}};
                    for (int[] size : sizes) {
                        report.append('\n').append(size[0]).append('x').append(size[1]);
                        for (int fps : new int[]{30,60}) {
                            report.append(" @").append(fps).append('=').append(video.areSizeAndRateSupported(size[0],size[1],fps));
                        }
                    }
                } catch (RuntimeException error) {
                    report.append("\nquery failed: ").append(error.getClass().getSimpleName());
                }
                report.append('\n');
            }
        }
        TextView output = new TextView(this);
        output.setTextIsSelectable(true);
        output.setText(report.toString());
        ScrollView scroll = new ScrollView(this);
        scroll.addView(output);
        setContentView(scroll);
    }
}
