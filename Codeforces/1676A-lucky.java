#include <iostream>
#include <iomanip>
#include <cmath>
#include <map>
#include <set>
#include <algorithm>
#include <vector>
#include <string>
#include <cstring>
#include <cstdio>

using namespace std;

typedef long double ld;
typedef long long i64;

const ld EPS = 1e-4;
const ld PI = 3.1415926535897932384626433832795;

struct point
{
	ld x, y;
};

point operator +(point a, point b)
{
	a.x += b.x;
	a.y += b.y;
	return a;
}
point operator -(point a, point b)
{
	a.x -= b.x;
	a.y -= b.y;
	return a;
}
point operator *(point a, ld z)
{
	a.x *= z;
	a.y *= z;
	return a;
}
point rotate(point a)
{
	swap(a.x, a.y);
	a.x = -a.x;
	return a;
}

struct line
{
	ld a, b, c;

	line(point p, point q)
	{
		a = p.y - q.y;
		b = q.x - p.x;
		c = - a * p.x - b * p.y;
	}
};

point intersect(line m, line n)
{
	point p;
	if (fabs(m.b) < EPS) swap(m, n);
	p.x = (n.b * m.c - m.b * n.c) / (m.b * n.a - n.b * m.a);
	p.y = - (m.a * p.x + m.c) / m.b;
    return p;
}

ld angle(point p)
{
	ld r = atan2(p.y, p.x);
	if (r < -EPS) r += 2 * PI;
	return r;
}

point p[3];
ld a[3];

ld gcd(ld a, ld b)
{
	for (int i = 3; i <= 100; ++i)
	{
		ld aa = a * 0.5 * i;
		ld bb = b * 0.5 * i;

		if (fabs(sin(aa)) < EPS && fabs(sin(bb)) < EPS)
		{
			return 2 * PI / i;
		}
	}
	return 2 * PI / 100;
}

ld dist2(point a, point b)
{
	return (a.x - b.x) * (a.x - b.x) + (a.y - b.y) * (a.y - b.y);
}

int main()
{
#ifdef ROOM_311
	freopen("input.txt", "rt", stdin);
	freopen("output.txt", "wt", stdout);
#endif
	cout << setiosflags(ios::fixed) << setprecision(9);

	for (int i = 0; i < 3; ++i)
	{
		cin >> p[i].x >> p[i].y;
	}

	point ab = (p[0] + p[1]) * 0.5;
	line l(ab, ab + rotate(p[1] - ab));
	point bc = (p[1] + p[2]) * 0.5;
	line m(bc, bc + rotate(p[1] - bc));
	point c = intersect(m, l);

	for (int i = 0; i < 3; ++i)
	{
		a[i] = angle(p[i] - c);
	}
	sort(a, a + 3);

	ld ang = gcd(a[2] - a[1], a[1] - a[0]);

	cout << 0.5 * dist2(c, p[0]) * sin(ang) * (2.0 * PI / ang);

	/*
	cout << endl;
	cout << 5.55 + 1 * cos(50 * PI / 100)  << " " << 5.55 + 1 * sin(50 * PI / 100) << endl;
	cout << 5.55 + 1 * cos(10 * PI / 100) << " " << 5.55 + 1 * sin(10 * PI / 100) << endl;
	cout << 5.55 + 1 * cos(20 * PI / 100)   << " " << 5.55 + 1 * sin(20 * PI / 100) << endl;
	*/

	return 0;
}
