package com.example.mathmate.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

object QuizSoundEffects {
    private const val SampleRate = 44_100
    private val correctSamples by lazy { generateApplause() }
    private val incorrectSamples by lazy { generateBuzz() }

    fun playCorrect(context: Context) {
        play(correctSamples)
    }

    fun playIncorrect(context: Context) {
        play(incorrectSamples)
    }

    private fun play(samples: ShortArray) {
        Thread {
            try {
                val audioFormat = AudioFormat.Builder()
                    .setSampleRate(SampleRate)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()

                val minBufferSize = AudioTrack.getMinBufferSize(
                    SampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                )

                val audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(audioFormat)
                    .setBufferSizeInBytes(maxOf(samples.size * 2, minBufferSize))
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(samples, 0, samples.size)
                audioTrack.play()

                while (audioTrack.playState == AudioTrack.PLAYSTATE_PLAYING) {
                    Thread.sleep(20)
                }
                audioTrack.release()
            } catch (_: Exception) {}
        }.start()
    }

    private fun generateApplause(): ShortArray {
        val durationSeconds = 1.0
        val totalSamples = (SampleRate * durationSeconds).toInt()
        val samples = ShortArray(totalSamples)
        val clapTimes = listOf(0.04, 0.16, 0.28, 0.40, 0.54, 0.68, 0.82)

        for (index in samples.indices) {
            val time = index.toDouble() / SampleRate.toDouble()
            var value = 0.0

            clapTimes.forEachIndexed { clapIndex, clapTime ->
                val burstStart = clapTime
                val burstDuration = 0.05 + (clapIndex * 0.006)
                val burstProgress = time - burstStart

                if (burstProgress in 0.0..burstDuration) {
                    val envelope = (1.0 - (burstProgress / burstDuration)).coerceIn(0.0, 1.0)
                    val clapNoise = (Random.nextDouble(-1.0, 1.0) + Random.nextDouble(-1.0, 1.0)) / 2.0
                    value += clapNoise * envelope * 12_000.0
                }
            }

            val shimmer = sin(2.0 * PI * 880.0 * time) * 2_000.0 * (1.0 - time)
            val clipped = (value + shimmer).coerceIn(Short.MIN_VALUE.toDouble(), Short.MAX_VALUE.toDouble())
            samples[index] = clipped.toInt().toShort()
        }
        return samples
    }

    private fun generateBuzz(): ShortArray {
        val durationSeconds = 0.25
        val totalSamples = (SampleRate * durationSeconds).toInt()
        val samples = ShortArray(totalSamples)
        val frequency = 200.0

        for (index in samples.indices) {
            val time = index.toDouble() / SampleRate.toDouble()
            val progress = time / durationSeconds
            val envelope = (1.0 - progress).coerceIn(0.0, 1.0)
            val tone = sin(2.0 * PI * frequency * time) * 14_000.0 * envelope
            val clipped = tone.coerceIn(Short.MIN_VALUE.toDouble(), Short.MAX_VALUE.toDouble())
            samples[index] = clipped.toInt().toShort()
        }
        return samples
    }
}
