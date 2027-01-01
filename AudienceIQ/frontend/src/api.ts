export type Summary={from:string;to:string;totalEvents:number;uniqueViewers:number;watchSeconds:number};
export type DailyMetric={date:string;totalEvents:number;watchSeconds:number};
export type ViewEvent={id:number;sourceEventId:string;viewerId:string;contentTitle:string;platform:string;region:string;viewedAt:string;watchSeconds:number};
export type EventPage={content:ViewEvent[];totalPages:number;totalElements:number};
async function get<T>(path:string):Promise<T>{
  const response=await fetch('/api/v1'+path);
  if(!response.ok) throw new Error('Request failed ('+response.status+')');
  return response.json() as Promise<T>;
}
const query=(from:string,to:string)=>new URLSearchParams({from,to}).toString();
export const api={
  summary:(from:string,to:string)=>get<Summary>('/analytics/summary?'+query(from,to)),
  daily:(from:string,to:string)=>get<DailyMetric[]>('/analytics/daily?'+query(from,to)),
  events:(page:number)=>get<EventPage>('/events?'+new URLSearchParams({page:String(page),size:'10'}))
};
