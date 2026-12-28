package io.github.octobot.syncdev.extension;

import android.view.View;

/**
 * Clickable span for inline images: opens the image viewer with the caption as its title.
 * Long-press behavior is delegated to a real {@link xa.d} so it matches plain links.
 *
 * @noinspection unused
 */
public class InlineImageClickableSpan implements ya.a {
    private final String url;
    private final String caption;
    private final xa.d delegate;

    public InlineImageClickableSpan(String url, String caption) {
        this.url = url;
        this.caption = caption;
        this.delegate = new xa.d(url);
    }

    @Override
    public void onClick(View view) {
        InlineImageCaptionExtension.openImageWithCaption(view.getContext(), url, caption);
    }

    @Override
    public void onLongClick(View view) {
        delegate.onLongClick(view);
    }
}
