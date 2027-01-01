import {useEffect,useState} from 'react';
import {api,type Summary,type DailyMetric,type EventPage} from './api';
const number=(n:number)=>new Intl.NumberFormat('en-IN').format(n);
const dateLabel=(day:string)=>new Date(day+'T00:00:00Z').toLocaleDateString('en-GB',{day:'numeric',month:'short',timeZone:'UTC'});
export default function App(){
  const [from,setFrom]=useState('2026-12-01');
  const [to,setTo]=useState('2026-12-14');
  const [range,setRange]=useState({from,to});
  const [summary,setSummary]=useState<Summary|null>(null);
  const [daily,setDaily]=useState<DailyMetric[]>([]);
  const [page,setPage]=useState(0);
  const [events,setEvents]=useState<EventPage|null>(null);
  const [error,setError]=useState('');
  const [eventError,setEventError]=useState('');
  const [loading,setLoading]=useState(true);
  useEffect(()=>{
    let active=true;setLoading(true);setError('');
    Promise.all([api.summary(range.from,range.to),api.daily(range.from,range.to)])
      .then(([s,d])=>{if(active){setSummary(s);setDaily(d);}})
      .catch(e=>{if(active)setError(e.message);})
      .finally(()=>{if(active)setLoading(false);});
    return()=>{active=false;};
  },[range]);
  useEffect(()=>{
    let active=true;setEventError('');
    api.events(page).then(e=>{if(active)setEvents(e);}).catch(e=>{if(active)setEventError(e.message);});
    return()=>{active=false;};
  },[page]);
  const max=Math.max(1,...daily.map(d=>d.totalEvents));
  return <div className="shell">
    <aside><div className="brand"><span className="mark">A</span> AudienceIQ</div><nav><a href="#overview">Overview</a><a href="#activity">Viewership</a><a href="#events">Event explorer</a></nav><p className="side-note">Local workspace<br/>Synthetic audience data</p></aside>
    <main id="overview"><header><div><p className="eyebrow">AUDIENCE ANALYTICS</p><h1>Overview</h1><p className="muted">Explore viewership and engagement across media platforms.</p></div><span className="environment"><i/> Development</span></header>
    <form className="filters" onSubmit={e=>{e.preventDefault();setRange({from,to});}}>
      <label>From<input type="date" required value={from} onChange={e=>setFrom(e.target.value)}/></label>
      <label>To<input type="date" required min={from} value={to} onChange={e=>setTo(e.target.value)}/></label>
      <button type="submit" disabled={loading}>Apply range</button>
    </form>
    {error?<p role="alert" className="error">{error}</p>:loading?<p className="muted" role="status">Loading report…</p>:summary&&<>
      <section className="metrics" aria-label="Summary">
        <div className="panel"><span>View events</span><strong>{number(summary.totalEvents)}</strong><small>All recorded sessions</small></div>
        <div className="panel"><span>Unique viewers</span><strong>{number(summary.uniqueViewers)}</strong><small>Across all platforms</small></div>
        <div className="panel"><span>Watch hours</span><strong>{(summary.watchSeconds/3600).toLocaleString('en-IN',{maximumFractionDigits:1})}</strong><small>Total engagement</small></div>
      </section>
      <section className="panel chart-panel" id="activity"><div className="section-head"><div><h2>Daily viewership</h2><p className="muted">Events recorded per day (UTC)</p></div><span className="legend"><i/> View events</span></div>
        <div className="chart" role="img" aria-label="Daily view events bar chart">
          {daily.map(d=><div className="bar-col" key={d.date} title={dateLabel(d.date)+': '+d.totalEvents+' events'}><span>{d.totalEvents}</span><div className="bar" style={{height:(d.totalEvents/max*100)+'%'}}/><small>{dateLabel(d.date)}</small></div>)}
        </div>
      </section>
    </>}
    <section className="panel event-panel" id="events"><div className="section-head"><div><h2>Recent viewing events</h2><p className="muted">Latest events across all dates</p></div><span className="muted">{events?number(events.totalElements)+' records':''}</span></div>
      {eventError?<p role="alert" className="error">{eventError}</p>:<div className="table-scroll"><table><thead><tr><th>Content</th><th>Platform</th><th>Region</th><th>Viewer</th><th>Duration</th><th>Viewed at (UTC)</th></tr></thead><tbody>{events?.content.map(e=><tr key={e.id}><td>{e.contentTitle}</td><td><span className="platform">{e.platform}</span></td><td>{e.region}</td><td>{e.viewerId}</td><td>{Math.round(e.watchSeconds/60)} min</td><td>{e.viewedAt.slice(0,16).replace('T',' ')}</td></tr>)}</tbody></table>{events?.content.length===0&&<p>No events found.</p>}</div>}
      <div className="pager"><button disabled={page===0} onClick={()=>setPage(p=>p-1)}>Previous</button><span>Page {page+1}{events?' of '+Math.max(1,events.totalPages):''}</span><button disabled={!events||page+1>=events.totalPages} onClick={()=>setPage(p=>p+1)}>Next</button></div>
    </section></main></div>;
}
