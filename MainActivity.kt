package com.toonfx.editor
import android.app.*; import android.os.*; import android.content.*; import android.net.*; import android.widget.*

class MainActivity:Activity(){
 lateinit var video:VideoView; lateinit var status:TextView
 override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_main)
  video=findViewById(R.id.videoView);status=findViewById(R.id.status)
  findViewById<Button>(R.id.importBtn).setOnClickListener{
   startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply{type="video/*";addCategory(Intent.CATEGORY_OPENABLE)},10)}
  findViewById<Button>(R.id.dub).setOnClickListener{choose("AI Dubbing","Bangla","English","Hindi")}
  findViewById<Button>(R.id.voice).setOnClickListener{choose("AI Voice","Male","Female","Cartoon","Robot","Natural AI")}
  findViewById<Button>(R.id.style).setOnClickListener{choose("AI Video Style","Anime","2D Cartoon","3D Cartoon","Comic","Cinematic")}
  findViewById<Button>(R.id.caption).setOnClickListener{toast("AI captions: speech-to-text + translation will be connected to the processing backend.")}
  listOf(R.id.cut,R.id.text,R.id.audio,R.id.speed,R.id.effects).forEach{id->findViewById<Button>(id).setOnClickListener{toast("Editor tool selected.")}}
  findViewById<Button>(R.id.export).setOnClickListener{toast("Export pipeline placeholder. Connect the render backend for real MP4 export.")}
 }
 fun choose(title:String,vararg items:String){AlertDialog.Builder(this).setTitle(title).setItems(items){_,which->status.text="$title: ${items[which]}";toast("${items[which]} selected")}.show()}
 fun toast(s:String)=Toast.makeText(this,s,Toast.LENGTH_SHORT).show()
 override fun onActivityResult(r:Int,c:Int,d:Intent?){super.onActivityResult(r,c,d);if(r==10&&c==RESULT_OK){d?.data?.let{video.setVideoURI(it);video.start();status.text="Video loaded • Ready for AI editing"}}}
}