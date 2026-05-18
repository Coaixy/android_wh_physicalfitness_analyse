package com.obs.services.internal.handler;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.obs.log.ILogger;
import com.obs.log.LoggerBuilder;
import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;
import org.xml.sax.Attributes;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class SimpleHandler extends DefaultHandler {
    private static final ILogger LOG = LoggerBuilder.getLogger((Class<?>) SimpleHandler.class);
    private Deque<SimpleHandler> handlerStack = new LinkedBlockingDeque();
    private StringBuilder textBuffer = new StringBuilder();
    protected XMLReader xr;

    public SimpleHandler(XMLReader xMLReader) {
        this.xr = xMLReader;
        this.handlerStack.push(this);
    }

    private void invokeMethodWithoutException(String str, String str2) {
        SimpleHandler peek = this.handlerStack.peek();
        if (peek == null) {
            ILogger iLogger = LOG;
            if (iLogger.isInfoEnabled()) {
                iLogger.info((CharSequence) ("non-existent SimpleHandler in " + getClass().getName()));
                return;
            }
            return;
        }
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        if (str2 != null) {
            objArr = new Object[]{str2};
            clsArr = new Class[]{String.class};
        }
        try {
            peek.getClass().getMethod(str, clsArr).invoke(peek, objArr);
        } catch (NoSuchMethodException unused) {
            ILogger iLogger2 = LOG;
            if (iLogger2.isDebugEnabled()) {
                iLogger2.debug((CharSequence) ("non-existent SimpleHandler subclass's method for '" + str + "' in " + getClass().getName()));
            }
        } catch (Throwable th) {
            ILogger iLogger3 = LOG;
            if (iLogger3.isErrorEnabled()) {
                iLogger3.error("Unable to invoke SimpleHandler subclass's method for '" + str + "' in " + getClass().getName(), th);
            }
        }
    }

    private void setReaderHandler(SimpleHandler simpleHandler) {
        this.xr.setContentHandler(simpleHandler);
        this.xr.setErrorHandler(simpleHandler);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) {
        this.textBuffer.append(cArr, i, i2);
    }

    public void controlReturned(SimpleHandler simpleHandler) {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        invokeMethodWithoutException(TtmlNode.END + str2, this.textBuffer.toString());
        this.textBuffer = new StringBuilder();
    }

    public boolean hasParentHandler() {
        return this.handlerStack.size() >= 2;
    }

    public void returnControlToParentHandler() {
        if (hasParentHandler()) {
            this.handlerStack.removeFirst();
            this.handlerStack.peek().controlReturned(this);
            setReaderHandler(this.handlerStack.peek());
            return;
        }
        ILogger iLogger = LOG;
        if (iLogger.isDebugEnabled()) {
            iLogger.debug((CharSequence) ("this class has no parent: " + getClass().getName()));
        }
    }

    public void setHandlerStack(Deque<SimpleHandler> deque) {
        this.handlerStack = deque;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        invokeMethodWithoutException("start" + str2, null);
    }

    public void transferControl(SimpleHandler simpleHandler) {
        simpleHandler.setHandlerStack(this.handlerStack);
        this.handlerStack.push(simpleHandler);
        setReaderHandler(this.handlerStack.peek());
    }
}
