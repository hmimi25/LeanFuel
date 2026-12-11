package app.forma;
import android.app.Activity;import android.content.*;import android.net.Uri;import android.os.*;import android.provider.MediaStore;import android.util.Base64;import android.webkit.*;import android.widget.Toast;import java.io.*;import androidx.core.content.FileProvider;
public class MainActivity extends Activity{
 static final String HOME="https://hmimi25.github.io/LeanFuel/";WebView w;
 @Override protected void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);setContentView(w);WebSettings s=w.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);s.setMediaPlaybackRequiresUserGesture(false);s.setSupportMultipleWindows(false);
  w.setBackgroundColor(0xFF020604);w.addJavascriptInterface(new Bridge(),"Android");
  w.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){Uri u=r.getUrl();if("hmimi25.github.io".equals(u.getHost()))return false;try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){}return true;}});
  w.setWebChromeClient(new WebChromeClient());
  if(b!=null)w.restoreState(b);else w.loadUrl(HOME);}
 @Override protected void onSaveInstanceState(Bundle o){super.onSaveInstanceState(o);w.saveState(o);}
 @Override public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}
 class Bridge{
  @JavascriptInterface public void saveFile(String b64,String name,String mime){try{byte[] d=Base64.decode(b64,Base64.DEFAULT);
   if(Build.VERSION.SDK_INT>=29){ContentValues v=new ContentValues();v.put(MediaStore.Downloads.DISPLAY_NAME,name);v.put(MediaStore.Downloads.MIME_TYPE,mime);
    Uri u=getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,v);if(u!=null){OutputStream o=getContentResolver().openOutputStream(u);o.write(d);o.close();}}
   File f=new File(getCacheDir(),name);FileOutputStream o=new FileOutputStream(f);o.write(d);o.close();
   Uri cu=FileProvider.getUriForFile(MainActivity.this,"app.forma.files",f);
   runOnUiThread(()->{if(Build.VERSION.SDK_INT>=29)Toast.makeText(MainActivity.this,"✓ Download: "+name,Toast.LENGTH_SHORT).show();
    Intent i=new Intent(Intent.ACTION_SEND);i.setType(mime);i.putExtra(Intent.EXTRA_STREAM,cu);i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(Intent.createChooser(i,name));});
  }catch(Exception e){runOnUiThread(()->Toast.makeText(MainActivity.this,"Error",Toast.LENGTH_SHORT).show());}}
 }
}
