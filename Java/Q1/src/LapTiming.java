public class LapTiming {
    private Time start;
    private Time end;
    private Time duration; // Apothikeush diarkeias

    public void setStart(Time start) {
        this.start = start;
        calculateDuration(); // ypologizw xana afou allaxe h arxh
    }

    public void setEnd(Time end) {
        this.end = end;
        calculateDuration(); // ypologizw xana afou allaxe to telos
    }

    private void calculateDuration() {
        if (start != null && end != null) {
            this.duration = Time.subtract(end, start);
        }
    }

    public Time getDuration() {
        return this.duration;
    }
}

/*
Apanthsh sthn erwthsh d:

Protimithike o tropos autos(dhladh to oti upologizw sthn allagh ta start/end), giati h methosos getDuration() kaleitai suxa sto kwdika tou programmatos.
Otan upologizw thn diarkeia, otan allazoun ta dedomena, glitwnw arithmo upoloismwn sto getDuration()kai to apotelesma einai oti 
h diarkeia upologizetai mono otan allazei, gegonos pou enisxuei thn apodosh tou programmatos
*/
